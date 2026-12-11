package com.oneclient.mods.nosupersecretsettings.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.menu.options.OptionsScreen;

/**
 * Removes the vanilla "Super Secret Settings..." button (id 8675309) from the
 * Options screen (ESC -> Options...). The slot it occupied is left empty, so
 * the other buttons stay where players expect them.
 */
@Mixin(OptionsScreen.class)
public abstract class OptionsScreenMixin extends Screen {

	@Unique
	private static final int SUPER_SECRET_SETTINGS_ID = 8675309;

	@Inject(method = "init", at = @At("TAIL"))
	private void noSuperSecretSettings$removeButton(CallbackInfo ci) {
		this.buttons.removeIf(button -> button.id == SUPER_SECRET_SETTINGS_ID);
	}
}
