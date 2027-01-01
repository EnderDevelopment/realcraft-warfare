package com.enderdevelopment.frontierarmory;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item FIELD_CARBINE = register("field_carbine");
    public static final Item RECON_DRONE = register("recon_drone");
    public static final Item ARMORED_TRANSPORT = register("armored_transport");
    public static final Item COUNTERMEASURE_BEACON = register("countermeasure_beacon");
    public static final Item COMMAND_RADIO = register("command_radio");

    private ModItems() {
    }

    private static Item register(String name) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(FrontierArmoryMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(new Item.Properties().setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.accept(FIELD_CARBINE);
            output.accept(ARMORED_TRANSPORT);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(RECON_DRONE);
            output.accept(COUNTERMEASURE_BEACON);
            output.accept(COMMAND_RADIO);
        });
    }
}
