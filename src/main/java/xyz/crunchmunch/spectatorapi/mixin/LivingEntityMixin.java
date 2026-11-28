package xyz.crunchmunch.spectatorapi.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.crunchmunch.spectatorapi.SpectatorAPI;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @ModifyReturnValue(
        method = "createItemStackToDrop",
        at = @At("RETURN")
    )
    private ItemEntity drop(ItemEntity original) {
        if (original != null && (Object) this instanceof ServerPlayer player && SpectatorAPI.isCustomSpectator(player)) {
            return null;
        }

        return original;
    }
}
