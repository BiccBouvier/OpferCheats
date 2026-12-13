package net.opfercheats.client.addon;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.opfercheats.client.config.ModuleConfigStore;
import net.opfercheats.client.module.ClientModule;
import net.opfercheats.client.module.ModuleRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class AddonManager {
   private static final Logger LOGGER = LoggerFactory.getLogger("Opfercheats");
   public static final String ENTRYPOINT = "opfercheats";
   private static final String CLIENT_PACKAGE = "net.opfercheats.client";
   private static List<OpferAddon> addons;
   private static boolean configLoaded;

   private AddonManager() {
   }

   public static List<OpferAddon> addons() {
      List<OpferAddon> loaded = addons;
      return loaded != null ? loaded : List.of();
   }

   public static void init() {
      if (addons == null) {
         List<OpferAddon> loaded = create();
         loaded.removeIf(addonx -> !run(addonx, "register its categories", OpferAddon::onRegisterCategories));
         loaded.removeIf(addonx -> {
            if (run(addonx, "initialise", OpferAddon::onInitialize)) {
               return false;
            }

            removeModules(addonx);
            return true;
         });

         for (OpferAddon addon : loaded) {
            LOGGER.info(
               "[Opfercheats] Loaded addon {} v{} by {}",
               new Object[]{addon.name(), addon.version(), addon.authors().isEmpty() ? "unknown" : String.join(", ", addon.authors())}
            );
         }

         addons = List.copyOf(loaded);
      }
   }

   public static void configLoaded() {
      if (addons != null && !configLoaded) {
         configLoaded = true;
         List<OpferAddon> loaded = new ArrayList<>(addons);
         loaded.removeIf(addon -> {
            if (run(addon, "start", OpferAddon::onConfigLoaded)) {
               return false;
            }

            removeModules(addon);
            return true;
         });
         addons = List.copyOf(loaded);
      }
   }

   private static List<OpferAddon> create() {
      List<OpferAddon> created = new ArrayList<>();

      List<EntrypointContainer<OpferAddon>> containers;
      try {
         containers = FabricLoader.getInstance().getEntrypointContainers("opfercheats", OpferAddon.class);
      } catch (RuntimeException | LinkageError e) {
         LOGGER.error("[Opfercheats] Could not list addons; starting without them", e);
         return created;
      }

      for (EntrypointContainer<OpferAddon> container : containers) {
         ModMetadata metadata = container.getProvider().getMetadata();

         OpferAddon addon;
         String pkg;
         try {
            addon = (OpferAddon)container.getEntrypoint();
            pkg = addon.getPackage();
         } catch (RuntimeException | LinkageError e) {
            LOGGER.error("[Opfercheats] Addon {} ({}) could not be created and is skipped", new Object[]{metadata.getName(), metadata.getId(), e});
            continue;
         }

         addon.bind(metadata);
         String problem = packageProblem(addon, pkg, created);
         if (problem != null) {
            LOGGER.error("[Opfercheats] Addon {} is skipped: {}", addon.name(), problem);
         } else {
            addon.packageName = pkg;
            created.add(addon);
         }
      }

      return created;
   }

   private static String packageProblem(OpferAddon addon, String pkg, List<OpferAddon> created) {
      if (pkg != null && addon.getClass().getName().startsWith(pkg + ".")) {
         if (overlap(pkg, "net.opfercheats.client")) {
            return "its package " + pkg + " overlaps Opfercheats' own (net.opfercheats.client)";
         }

         for (OpferAddon other : created) {
            if (overlap(pkg, other.packageName)) {
               return "its package "
                  + pkg
                  + " overlaps "
                  + other.name()
                  + "'s ("
                  + other.packageName
                  + "); an addon made from the template needs its package renamed";
            }
         }

         return null;
      } else {
         return "getPackage() is \"" + pkg + "\", which doesn't hold its class " + addon.getClass().getName();
      }
   }

   private static boolean overlap(String a, String b) {
      return (a + ".").startsWith(b + ".") || (b + ".").startsWith(a + ".");
   }

   private static boolean run(OpferAddon addon, String step, Consumer<OpferAddon> action) {
      try {
         action.accept(addon);
         return true;
      } catch (RuntimeException | LinkageError e) {
         LOGGER.error("[Opfercheats] Addon {} failed to {} and is skipped{}", new Object[]{addon.name(), step, reportHint(addon), e});
         return false;
      }
   }

   private static String reportHint(OpferAddon addon) {
      try {
         OpferAddon.GithubRepo repo = addon.getRepo();
         String where = repo != null ? repo.url() + "/issues" : addon.getWebsite();
         return where != null ? " - report it at " + where : "";
      } catch (RuntimeException | LinkageError e) {
         return "";
      }
   }

   private static void removeModules(OpferAddon addon) {
      String prefix = addon.packageName + ".";

      for (ClientModule module : ModuleRegistry.all()) {
         if (module.getClass().getName().startsWith(prefix)) {
            ModuleConfigStore.getInstance().release(module);
            if (module.isEnabled()) {
               module.setEnabled(false);
            }

            ModuleRegistry.remove(module);
         }
      }
   }
}
