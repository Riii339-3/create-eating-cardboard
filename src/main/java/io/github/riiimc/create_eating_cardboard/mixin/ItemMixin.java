package io.github.riiimc.create_eating_cardboard.mixin;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

@Mixin(Item.class)
public abstract class ItemMixin {

    @Inject(method = "isEdible", at = @At("HEAD"), cancellable = true)
    private void isEdible(CallbackInfoReturnable<Boolean> cir) {
        Item self = (Item)(Object)this;

        if (self == ForgeRegistries.ITEMS.getValue(new ResourceLocation("create", "cardboard"))) {
            cir.setReturnValue(true);
        }
    }


    @Inject(method = "getFoodProperties", at = @At("HEAD"), cancellable = true)
    private void getFood(CallbackInfoReturnable<FoodProperties> cir) {

        Item self = (Item)(Object)this;

        if (self == ForgeRegistries.ITEMS.getValue(new ResourceLocation("create", "cardboard"))) {
            cir.setReturnValue(new FoodProperties.Builder()
                    .nutrition(0)
                    .saturationMod(0.0f)
                    .alwaysEat()
                    .build());
        }
    }
}