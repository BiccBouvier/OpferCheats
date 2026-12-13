package net.opfercheats.core.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.opfercheats.client.module.impl.movement.FlyModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Environment(EnvType.CLIENT)
@Mixin(class_1297.class)
public abstract class MixinFlyEntity {
   @ModifyReturnValue(method = "method_5799", at = @At("RETURN"))
   private boolean opfercheats$flyIsInWater(boolean original) {
      return original && !this.opfercheats$flyAffects();
   }

   @ModifyReturnValue(method = "method_5771", at = @At("RETURN"))
   private boolean opfercheats$flyIsInLava(boolean original) {
      return original && !this.opfercheats$flyAffects();
   }

   @ModifyExpressionValue(method = "method_5790", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_5869()Z"))
   private boolean opfercheats$flyIsUnderWater(boolean original) {
      return original && !this.opfercheats$flyAffects();
   }

   @Unique
   private boolean opfercheats$flyAffects() {
      return FlyModule.active != null && (Object) this == class_310.method_1551().field_1724;
   }
}
