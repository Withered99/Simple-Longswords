package dev.withered.longswords.item;

import dev.withered.longswords.SimpleLongswords;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class ModItems {
    public static final ResourceLocation BASE_ENTITY_REACH_ID =
            ResourceLocation.fromNamespaceAndPath(SimpleLongswords.MOD_ID, "base_entity_reach");

    public static final Item WOODEN_LONGSWORD = registerItem("wooden_longsword",
            new SwordItem(Tiers.WOOD,
                    new Item.Properties().attributes(
                            createLongswordAttributes(Tiers.WOOD, 4.5f, -2.8f, 0.5)
                    )));
    public static final Item STONE_LONGSWORD = registerItem("stone_longsword",
            new SwordItem(Tiers.STONE,
                    new Item.Properties().attributes(
                            createLongswordAttributes(Tiers.STONE, 4.5f, -2.8f, 0.5)
                    )));
    public static final Item IRON_LONGSWORD = registerItem("iron_longsword",
            new SwordItem(Tiers.IRON,
                    new Item.Properties().attributes(
                            createLongswordAttributes(Tiers.IRON, 4.5f, -2.8f, 0.5)
                    )));
    public static final Item GOLDEN_LONGSWORD = registerItem("golden_longsword",
            new SwordItem(Tiers.GOLD,
                    new Item.Properties().attributes(
                            createLongswordAttributes(Tiers.GOLD, 4.5f, -2.8f, 0.5)
                    )));
    public static final Item DIAMOND_LONGSWORD = registerItem("diamond_longsword",
            new SwordItem(Tiers.DIAMOND,
                    new Item.Properties().attributes(
                            createLongswordAttributes(Tiers.DIAMOND, 4.5f, -2.8f, 0.5)
                    )));
    public static final Item NETHERITE_LONGSWORD = registerItem("netherite_longsword",
            new SwordItem(Tiers.NETHERITE,
                    new Item.Properties().attributes(
                            createLongswordAttributes(Tiers.NETHERITE, 4.5f, -2.8f, 0.5)
                    )));

    public static ItemAttributeModifiers createLongswordAttributes(Tier tier, float attackDamageBonus, float attackSpeed, double reachBonus) {
        return ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                Item.BASE_ATTACK_DAMAGE_ID,
                                attackDamageBonus + tier.getAttackDamageBonus(),
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_SPEED,
                        new AttributeModifier(
                                Item.BASE_ATTACK_SPEED_ID,
                                attackSpeed,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ENTITY_INTERACTION_RANGE,
                        new AttributeModifier(
                                BASE_ENTITY_REACH_ID,
                                reachBonus,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .build();
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(SimpleLongswords.MOD_ID, name), item);
    }
    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.addAfter(Items.NETHERITE_SWORD, WOODEN_LONGSWORD);
            entries.addAfter(WOODEN_LONGSWORD, STONE_LONGSWORD);
            entries.addAfter(STONE_LONGSWORD, IRON_LONGSWORD);
            entries.addAfter(IRON_LONGSWORD, GOLDEN_LONGSWORD);
            entries.addAfter(GOLDEN_LONGSWORD, DIAMOND_LONGSWORD);
            entries.addAfter(DIAMOND_LONGSWORD, NETHERITE_LONGSWORD);
        });
    }
}
