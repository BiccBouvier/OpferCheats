package net.opfercheats.core.mixin;

import net.opfercheats.client.module.impl.render.character.CharacterHolder;
import net.opfercheats.client.module.impl.render.character.WornCharacter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10055;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Environment(EnvType.CLIENT)
@Mixin(class_10055.class)
public abstract class MixinCharacterAvatarRenderState implements CharacterHolder {
   @Unique
   private WornCharacter opfercheats$character;
   @Unique
   private float opfercheats$seat;

   @Override
   public WornCharacter opfercheats$character() {
      return this.opfercheats$character;
   }

   @Override
   public void opfercheats$setCharacter(WornCharacter character) {
      this.opfercheats$character = character;
   }

   @Override
   public float opfercheats$seat() {
      return this.opfercheats$seat;
   }

   @Override
   public void opfercheats$setSeat(float knee) {
      this.opfercheats$seat = knee;
   }
}
