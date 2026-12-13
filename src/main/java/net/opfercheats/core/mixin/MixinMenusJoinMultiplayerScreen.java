package net.opfercheats.core.mixin;

import net.opfercheats.client.gui.OpferTitleScreen;
import net.opfercheats.client.gui.mainmenu.MultiplayerOverlay;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import net.minecraft.class_500;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(class_500.class)
public abstract class MixinMenusJoinMultiplayerScreen extends class_437 {
   @Unique
   private MultiplayerOverlay opfercheats$overlay;

   protected MixinMenusJoinMultiplayerScreen(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_25426", at = @At("TAIL"))
   private void opfercheats$addOverlay(CallbackInfo ci) {
      this.opfercheats$overlay = OpferTitleScreen.enabled() ? new MultiplayerOverlay((class_500)(Object)this) : null;
      if (this.opfercheats$overlay != null) {
         this.opfercheats$overlay.show();
      }
   }

   @Inject(method = "method_48640", at = @At("TAIL"))
   private void opfercheats$showOverlay(CallbackInfo ci) {
      if (this.opfercheats$overlay != null) {
         this.opfercheats$overlay.show();
      }
   }

   @Inject(method = "method_25432", at = @At("TAIL"))
   private void opfercheats$hideOverlay(CallbackInfo ci) {
      if (this.opfercheats$overlay != null) {
         this.opfercheats$overlay.hide();
      }
   }

   @Inject(method = "method_25404", at = @At("HEAD"), cancellable = true)
   private void opfercheats$overlayKeys(class_11908 event, CallbackInfoReturnable<Boolean> cir) {
      if (this.opfercheats$overlay != null && this.opfercheats$overlay.keyPressed(event.comp_4795())) {
         cir.setReturnValue(true);
      }
   }

   public boolean method_25402(class_11909 event, boolean doubleClick) {
      return this.opfercheats$takesPointer() || super.method_25402(event, doubleClick);
   }

   public boolean method_25406(class_11909 event) {
      return this.opfercheats$takesPointer() || super.method_25406(event);
   }

   public boolean method_25403(class_11909 event, double dragX, double dragY) {
      return this.opfercheats$takesPointer() || super.method_25403(event, dragX, dragY);
   }

   public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
      return this.opfercheats$takesPointer() || super.method_25401(mouseX, mouseY, scrollX, scrollY);
   }

   @Unique
   private boolean opfercheats$takesPointer() {
      return this.opfercheats$overlay != null && this.opfercheats$overlay.takesPointer();
   }
}
