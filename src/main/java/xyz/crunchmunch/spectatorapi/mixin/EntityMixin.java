package xyz.crunchmunch.spectatorapi.mixin;

import java.util.Set;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import xyz.crunchmunch.spectatorapi.SpectatorAPI;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow @Final private Set<String> tags;

    @WrapWithCondition(method = "push(Lnet/minecraft/world/entity/Entity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;push(DDD)V", ordinal = 1))
    private boolean disablePushIfSpectator(Entity instance, double x, double y, double z) {
        if (!((Object) this instanceof ServerPlayer player))
            return true;

        return !SpectatorAPI.isCustomSpectator(player);
    }

    @WrapWithCondition(method = "checkFallDamage", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;fallOn(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/Entity;D)V"))
    private boolean disableFallOnIfSpectator(Block instance, Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
        if (!((Object) this instanceof ServerPlayer player))
            return true;

        return !SpectatorAPI.isCustomSpectator(player);
    }

    @WrapWithCondition(method = "applyEffectsFromBlocks(Ljava/util/List;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;stepOn(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/Entity;)V"))
    private boolean disableStepOnIfSpectator(Block instance, Level level, BlockPos pos, BlockState onState, Entity entity) {
        if (!((Object) this instanceof ServerPlayer player))
            return true;

        return !SpectatorAPI.isCustomSpectator(player);
    }
}
