package net.opfercheats.core.mixin;

import net.opfercheats.client.module.impl.misc.FreecamModule;
import net.opfercheats.client.module.impl.render.XrayModule;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2338;
import net.minecraft.class_852;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(class_852.class)
public abstract class MixinVisGraph {
   @Inject(method = "method_3682", at = @At("HEAD"), cancellable = true)
   private void opfercheats$noOcclusion(class_2338 pos, CallbackInfo ci) {
      if (XrayModule.active != null || FreecamModule.active != null) {
         ci.cancel();
      }
   }
}
