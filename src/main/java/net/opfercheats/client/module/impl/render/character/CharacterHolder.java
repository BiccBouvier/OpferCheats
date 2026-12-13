package net.opfercheats.client.module.impl.render.character;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface CharacterHolder {
   WornCharacter opfercheats$character();

   void opfercheats$setCharacter(WornCharacter var1);

   float opfercheats$seat();

   void opfercheats$setSeat(float var1);
}
