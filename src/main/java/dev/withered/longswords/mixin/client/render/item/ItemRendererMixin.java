package dev.withered.longswords.mixin.client.render.item;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.withered.longswords.client.render.item.ModItemRenderer;
import dev.withered.longswords.item.ModItems;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {

    @Shadow
    @Final
    private ItemModelShaper itemModelShaper;

    @Shadow
    public abstract ItemModelShaper getItemModelShaper();

    @ModifyVariable(
            method = "render(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IILnet/minecraft/client/resources/model/BakedModel;)V",
            at = @At("HEAD"),
            argsOnly = true
    )
    public BakedModel renderItem(
            BakedModel bakedModel,
            @Local(argsOnly = true) ItemStack stack,
            @Local(argsOnly = true) ItemDisplayContext displayContext
    ) {
        if (stack.is(ModItems.WOODEN_LONGSWORD) && (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED)) {
            return getItemModelShaper().getModelManager().getModel(ModItemRenderer.WOODEN_LONGSWORD_GUI);
        }
        if (stack.is(ModItems.STONE_LONGSWORD) && (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED)) {
            return getItemModelShaper().getModelManager().getModel(ModItemRenderer.STONE_LONGSWORD_GUI);
        }
        if (stack.is(ModItems.IRON_LONGSWORD) && (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED)) {
            return getItemModelShaper().getModelManager().getModel(ModItemRenderer.IRON_LONGSWORD_GUI);
        }
        if (stack.is(ModItems.GOLDEN_LONGSWORD) && (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED)) {
            return getItemModelShaper().getModelManager().getModel(ModItemRenderer.GOLDEN_LONGSWORD_GUI);
        }
        if (stack.is(ModItems.DIAMOND_LONGSWORD) && (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED)) {
            return getItemModelShaper().getModelManager().getModel(ModItemRenderer.DIAMOND_LONGSWORD_GUI);
        }
        if (stack.is(ModItems.NETHERITE_LONGSWORD) && (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND || displayContext == ItemDisplayContext.FIXED)) {
            return getItemModelShaper().getModelManager().getModel(ModItemRenderer.NETHERITE_LONGSWORD_GUI);
        }
        return bakedModel;
    }

    @ModifyVariable(
            method = "getModel",
            at = @At("STORE"),
            ordinal = 1
    )
    public BakedModel getHeldItemModelMixin(BakedModel bakedModel, @Local(argsOnly = true) ItemStack stack) {
        if (stack.is(ModItems.WOODEN_LONGSWORD)) {
            return this.itemModelShaper.getModelManager().getModel(ModItemRenderer.WOODEN_LONGSWORD);
        }
        if (stack.is(ModItems.STONE_LONGSWORD)) {
            return this.itemModelShaper.getModelManager().getModel(ModItemRenderer.STONE_LONGSWORD);
        }
        if (stack.is(ModItems.IRON_LONGSWORD)) {
            return this.itemModelShaper.getModelManager().getModel(ModItemRenderer.IRON_LONGSWORD);
        }
        if (stack.is(ModItems.GOLDEN_LONGSWORD)) {
            return this.itemModelShaper.getModelManager().getModel(ModItemRenderer.GOLDEN_LONGSWORD);
        }
        if (stack.is(ModItems.DIAMOND_LONGSWORD)) {
            return this.itemModelShaper.getModelManager().getModel(ModItemRenderer.DIAMOND_LONGSWORD);
        }
        if (stack.is(ModItems.NETHERITE_LONGSWORD)) {
            return this.itemModelShaper.getModelManager().getModel(ModItemRenderer.NETHERITE_LONGSWORD);
        }
        return bakedModel;
    }
}
