package dev.lumen.fadingdrops.client.mixin;

import dev.lumen.fadingdrops.client.FadingDropsClient;
import dev.lumen.fadingdrops.client.FadingDropsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
    private static int  fadingdrops$realAge(ItemEntity item) {
        MinecraftServer server = Minecraft.getInstance().getSingleplayerServer();
        if (server != null) {
            ServerLevel level = server.getLevel(item.level().dimension());
            if (level != null) {
                Entity real = level.getEntity(item.getId());
                if (real instanceof ItemEntity realitem) {
                    return realitem.getAge();
                }
            }
        }
        return item.getAge();
    }
    @Inject(at = @At("HEAD"), method = "shouldRender", cancellable = true)
    private void fadingdrops$hideItems(Entity entity, Frustum culler, double camX, double camY, double camZ, float partialTicks, CallbackInfoReturnable<Boolean> cir) {
        FadingDropsConfig config = FadingDropsClient.CONFIG;
        if (config.enabled == false) {
            return;
        }
        if (entity instanceof ItemEntity item) {
            int age = fadingdrops$realAge(item);
            int left = config.lifespanTicks - age;
            int speed;
            if (left > 200) {
                speed = 5;
            } else if (left > 100) {
                speed = 3;
            } else {
                speed = 2;
            }
            if (left > 0 && left < config.blinkSeconds * 20 && (age / speed) % 2 == 0) {
                cir.setReturnValue(false);
            }
        }
    }
}
