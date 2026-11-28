package xyz.crunchmunch.spectatorapi.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.crunchmunch.spectatorapi.SpectatorAPI;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
    @ModifyReturnValue(
        method = "drop(Lnet/minecraft/world/item/ItemStack;ZLnet/minecraft/util/Prediction;)Lnet/minecraft/world/entity/item/ItemEntity;",
        at = @At("RETURN")
    )
    private ItemEntity drop(ItemEntity original) {
        if (original != null && SpectatorAPI.isCustomSpectator((ServerPlayer) (Object) this)) {
            return null;
        }

        return original;
    }
}
