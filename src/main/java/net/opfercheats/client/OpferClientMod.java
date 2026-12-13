package net.opfercheats.client;

import net.opfercheats.client.addon.AddonManager;
import net.opfercheats.client.config.HudTheme;
import net.opfercheats.client.config.ModuleConfigStore;
import net.opfercheats.client.config.ProfileAutoLoad;
import net.opfercheats.client.config.ThemeStore;
import net.opfercheats.client.esp.ChunkScanner;
import net.opfercheats.client.event.impl.PacketAppliedEvent;
import net.opfercheats.client.event.impl.PacketReceiveNettyEvent;
import net.opfercheats.client.event.impl.Render2DEvent;
import net.opfercheats.client.event.impl.TickEvent;
import net.opfercheats.client.gui.BorderlessFullscreen;
import net.opfercheats.client.gui.HudLayoutStore;
import net.opfercheats.client.gui.HudRenderer;
import net.opfercheats.client.gui.ImGuiScreen;
import net.opfercheats.client.gui.LoadingScreens;
import net.opfercheats.client.gui.StaffGhost;
import net.opfercheats.client.gui.ToggleToasts;
import net.opfercheats.client.imgui.ImGuiManager;
import net.opfercheats.client.input.ModuleKeybinds;
import net.opfercheats.client.module.ModuleRegistry;
import net.opfercheats.client.module.impl.misc.noinvleak.StreamOverlay;
import net.opfercheats.client.util.BlockEntityLeakTracker;
import net.opfercheats.client.util.combat.CombatTarget;
import net.opfercheats.client.util.netherite.NetheriteChunkTracker;
import net.opfercheats.client.util.playerbypass.PlayerBypassLightTracker;
import net.opfercheats.client.util.playerbypass.ProtectedChunkStore;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3675;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public final class OpferClientMod implements ClientModInitializer {
   public static final Logger LOGGER = LoggerFactory.getLogger("Opfercheats");
   public static final class_2960 SPAWNER_NOTIFY_SOUND_ID = class_2960.method_60655("opfercheats", "spawner_notify");
   public static final class_3414 SPAWNER_NOTIFY_SOUND = class_3414.method_47908(SPAWNER_NOTIFY_SOUND_ID);
   public static final class_11900 KEY_CATEGORY = class_11900.method_74698(class_2960.method_60655("opfercheats", "controls"));
   private static class_304 openGuiKey;
   private final ModuleKeybinds keybinds = new ModuleKeybinds();
   private static final Object LEAK_TRACKER_OWNER = new Object();
   private static final Object PLAYER_BYPASS_TRACKER_OWNER = new Object();
   private static final Object NETHERITE_TRACKER_OWNER = new Object();

   public void onInitializeClient() {
      LOGGER.info("[Opfercheats] Initialising");
      AddonManager.init();
      ImGuiManager.getInstance().setHudRenderer(HudRenderer.getInstance()::render, HudRenderer.getInstance()::hasWork);
      ImGuiManager.getInstance().setStreamRenderer(StreamOverlay::drawFakes, StreamOverlay::hasFakes);
      ImGuiManager.getInstance().setToastRenderer(ToggleToasts::render, ToggleToasts::hasWork);
      ImGuiManager.getInstance().setOverlayRenderer(LoadingScreens::render, LoadingScreens::hasWork);
      ImGuiManager.getInstance().setAlertRenderer(StaffGhost::render, StaffGhost::hasWork);
      Render2DEvent.TYPE.listen(StaffGhost.class, StaffGhost::renderNote);
      ChunkScanner.init();
      PacketReceiveNettyEvent.TYPE.listen(LEAK_TRACKER_OWNER, event -> BlockEntityLeakTracker.ingest(event.packet));
      PacketAppliedEvent.TYPE.listen(PLAYER_BYPASS_TRACKER_OWNER, event -> PlayerBypassLightTracker.onPacketApplied(event.packet));
      TickEvent.TYPE.listen(PLAYER_BYPASS_TRACKER_OWNER, event -> PlayerBypassLightTracker.onTick());
      TickEvent.TYPE.listen(BorderlessFullscreen.class, event -> BorderlessFullscreen.tick());
      CombatTarget.install();
      PacketAppliedEvent.TYPE.listen(NETHERITE_TRACKER_OWNER, event -> NetheriteChunkTracker.onPacketApplied(event.packet));
      ToggleToasts.install();
      ProfileAutoLoad.install();
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)client -> {
         HudLayoutStore.getInstance().save();
         ModuleConfigStore.getInstance().save();
         ThemeStore.get().save();
         HudTheme.get().save();
         ProtectedChunkStore.get().flushAndWait();
         StreamOverlay.stop();
      });
      openGuiKey = KeyBindingHelper.registerKeyBinding(new class_304("key.opfercheats.open_gui", class_307.field_1668, 344, KEY_CATEGORY));
      ModuleConfigStore.getInstance().load();
      AddonManager.configLoaded();
      ClientTickEvents.END_CLIENT_TICK
         .register(
            (EndTick)client -> {
               ModuleConfigStore.getInstance().applyPendingEnabled();

               while (openGuiKey.method_1436()) {
                  if (client.field_1755 instanceof ImGuiScreen) {
                     client.method_1507(null);
                  } else {
                     client.method_1507(new ImGuiScreen());
                  }
               }

               this.keybinds
                  .update(ModuleRegistry.all(), OpferClientMod::isBoundKeyDown, client.field_1755 == null && client.method_1569() && client.field_1724 != null);
               ModuleConfigStore.getInstance().tickAutosave();
            }
         );
   }

   private static boolean isBoundKeyDown(int key) {
      class_310 client = class_310.method_1551();
      return key >= 1000 ? GLFW.glfwGetMouseButton(client.method_22683().method_4490(), key - 1000) == 1 : class_3675.method_15987(client.method_22683(), key);
   }
}
