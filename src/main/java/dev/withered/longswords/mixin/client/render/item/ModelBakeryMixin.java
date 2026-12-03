package dev.withered.longswords.mixin.client.render.item;

import dev.withered.longswords.client.render.item.ModItemRenderer;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelBakery.class)
public abstract class ModelBakeryMixin {
    @Shadow
    protected abstract void loadSpecialItemModelAndDependencies(ModelResourceLocation id);

    @Inject(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/resources/model/ModelBakery;loadSpecialItemModelAndDependencies(Lnet/minecraft/client/resources/model/ModelResourceLocation;)V",
                    ordinal = 1
            )
    )
    private void onInit(CallbackInfo ci) {
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.WOODEN_LONGSWORD);
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.WOODEN_LONGSWORD_GUI);

        this.loadSpecialItemModelAndDependencies(ModItemRenderer.STONE_LONGSWORD);
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.STONE_LONGSWORD_GUI);

        this.loadSpecialItemModelAndDependencies(ModItemRenderer.IRON_LONGSWORD);
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.IRON_LONGSWORD_GUI);

        this.loadSpecialItemModelAndDependencies(ModItemRenderer.GOLDEN_LONGSWORD);
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.GOLDEN_LONGSWORD_GUI);

        this.loadSpecialItemModelAndDependencies(ModItemRenderer.DIAMOND_LONGSWORD);
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.DIAMOND_LONGSWORD_GUI);

        this.loadSpecialItemModelAndDependencies(ModItemRenderer.NETHERITE_LONGSWORD);
        this.loadSpecialItemModelAndDependencies(ModItemRenderer.NETHERITE_LONGSWORD_GUI);
    }
}
