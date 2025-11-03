package com.example.testmod;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, TestMod.MODID);

    // Магический кристалл
    public static final RegistryObject<Item> MAGIC_CRYSTAL = ITEMS.register("magic_crystal",
        () -> new Item(new Item.Properties()
            .rarity(Rarity.RARE)
            .stacksTo(16)));

    // Светящаяся пыль
    public static final RegistryObject<Item> GLOWING_DUST = ITEMS.register("glowing_dust",
        () -> new Item(new Item.Properties()
            .rarity(Rarity.UNCOMMON)
            .stacksTo(64)));

    // Магический посох
    public static final RegistryObject<Item> MAGIC_STAFF = ITEMS.register("magic_staff",
        () -> new Item(new Item.Properties()
            .rarity(Rarity.EPIC)
            .stacksTo(1)
            .durability(100)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
