package net.opfercheats.core.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.opfercheats.client.event.impl.PlayerMoveEvent;
import net.opfercheats.client.module.impl.misc.FreecamModule;
import net.opfercheats.client.util.pvp.ServerRotation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1313;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(class_746.class)
public abstract class MixinLocalPlayer {
   @WrapMethod(method = "method_5784")
   private void opfercheats$onMove(class_1313 type, class_243 movement, Operation<Void> original) {
      if (!PlayerMoveEvent.TYPE.hasListeners()) {
         original.call(new Object[]{type, movement});
      } else {
         PlayerMoveEvent.move(movement, changed -> original.call(new Object[]{type, changed}));
      }
   }

   @Inject(method = "method_5773", at = @At("HEAD"))
   private void opfercheats$walkServerRotation(CallbackInfo ci) {
      class_746 self = (class_746)(Object)this;
      if (class_310.method_1551().field_1724 == self) {
         ServerRotation.applyForMovement(self);
      }
   }

   @Inject(method = "method_5773", at = @At("RETURN"))
   private void opfercheats$finishServerRotation(CallbackInfo ci) {
      ServerRotation.finishTick((class_746)(Object)this);
   }

   @Inject(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_744;method_3129()V", shift = Shift.AFTER))
   private void opfercheats$freecamAfterInput(CallbackInfo ci) {
      class_746 self = (class_746)(Object)this;
      class_310 mc = class_310.method_1551();
      if (mc.field_1724 == self) {
         FreecamModule.drive(mc);
      }
   }

   @Inject(method = "method_3136", at = @At("HEAD"))
   private void opfercheats$freecamBeforeSend(CallbackInfo ci) {
      class_746 self = (class_746)(Object)this;
      class_310 mc = class_310.method_1551();
      if (mc.field_1724 == self) {
         FreecamModule.drive(mc);
      }
   }

   @Inject(method = "method_3136", at = @At("RETURN"))
   private void opfercheats$swapOutServerRotation(CallbackInfo ci) {
      class_746 self = (class_746)(Object)this;
      if (class_310.method_1551().field_1724 == self) {
         ServerRotation.afterSend(self);
      }
   }
}
