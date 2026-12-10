package com.example.mixin.client;

import com.example.client.controller.ControllerConfig;
import com.example.client.controller.ControllerManager;
import com.example.client.controller.FlyingController;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.class_310;
import net.minecraft.class_312;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * reconstructed from the tested flightfix.1 bytecode.
 * allows controller-based flight input when the
 * minecraft window is unfocused.
 */
@Mixin(class_312.class)
public class FlightMouseFocusMixin {

    @ModifyExpressionValue(
        method = "method_55793()V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/class_310;method_1569()Z",
            shift = At.Shift.NONE
        ),
        remap = false
    )
    private boolean processFlightStickWhenUnfocused(boolean focused) {

        if (focused || !ControllerConfig.isOutOfFocusInputEnabled()) {
            return focused;
        }

        class_310 client = class_310.method_1551();

        return client.field_1755 == null
            && ControllerManager.isControllerConnected()
            && FlyingController.isRidingFlyingPokemon(client);
    }
}
