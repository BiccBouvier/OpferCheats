package net.opfercheats.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class ClientBrand {
   public static final String NAME = "Opfercheats";
   public static final String WINDOW_TITLE = "Opfercheats";
   public static final String LOGGER_NAME = "Opfercheats";

   private ClientBrand() {
   }
}
