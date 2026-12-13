package net.opfercheats.client.module;

import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Opferclient: Cheats an oder aus.
 *
 * Der Launcher startet Minecraft mit -Dopfercheats.cheats=true, wenn beim Profil "Opfercheats" an ist.
 * Ohne diesen Schalter (oder in anderen Launchern) laufen nur die normalen Module:
 * Cheat-Module sind dann unsichtbar und lassen sich weder per Menü noch per Taste einschalten.
 */
@Environment(EnvType.CLIENT)
public final class CheatMode {
   private static final boolean CHEATS = Boolean.parseBoolean(System.getProperty("opfercheats.cheats", "false"));

   /** Normale Module, die es auch ohne Cheats gibt (Klassennamen). */
   private static final Set<String> NORMAL = Set.of(
      // Anzeige und Aussehen
      "ZoomModule",
      "FreelookModule",
      "FullbrightModule",
      "TimeChangerModule",
      "LowHealthWarningModule",
      "CustomCrosshairModule",
      "CustomFovModule",
      "CustomGlintModule",
      "SwingAnimationModule",
      "SlowSwingModule",
      "HandModelModule",
      "HandsModule",
      "HandAuraModule",
      "WeaponInspectModule",
      "MotionBlurModule",
      "ColorGradingModule",
      "AtmosphereModule",
      "HitParticlesModule",
      "JumpCirclesModule",
      "BlockOverlayModule",
      "NoRenderModule",
      "TotemSpiritModule",
      "CharacterModule",
      "SkinChangeModule",
      // HUD und Komfort
      "HudModule",
      "SpotifyHudModule",
      "HotkeysModule",
      "PerformanceModule",
      "RenderDistanceToggleModule",
      "SprintModule",
      "SneakModule",
      "NameProtectModule",
      "AutoReconnectModule",
      "WeatherNotifierModule",
      "ChatMacroModule"
   );

   /** Gibt es gar nicht mehr (Anubis-Wüstenkram, Discord-Status). */
   private static final Set<String> REMOVED = Set.of(
      "PharaohHeaddressModule",
      "FloatingRelicsModule",
      "RelicParticlesModule",
      "DiscordPresenceModule"
   );

   private CheatMode() {
   }

   public static boolean cheatsOn() {
      return CHEATS;
   }

   public static boolean isCheat(ClientModule module) {
      return !NORMAL.contains(module.getClass().getSimpleName());
   }

   /** Darf im Menü auftauchen? */
   public static boolean visible(ClientModule module) {
      if (REMOVED.contains(module.getClass().getSimpleName())) {
         return false;
      }

      return CHEATS || !isCheat(module);
   }

   /** Darf eingeschaltet oder ausgelöst werden? */
   public static boolean allowed(ClientModule module) {
      return visible(module);
   }
}
