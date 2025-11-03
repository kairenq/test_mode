package com.example.testmod;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, TestMod.MODID);

    // Магический блок
    public static final RegistryObject<Block> MAGIC_BLOCK = BLOCKS.register("magic_block",
        () -> new Block(BlockBehaviour.Properties.of()
            .strength(3.0f, 6.0f)
            .sound(SoundType.AMETHYST)
            .requiresCorrectToolForDrops()));

    // Светящийся блок
    public static final RegistryObject<Block> GLOWING_BLOCK = BLOCKS.register("glowing_block",
        () -> new Block(BlockBehaviour.Properties.of()
            .strength(2.0f, 4.0f)
            .sound(SoundType.GLASS)
            .lightLevel(state -> 15)
            .requiresCorrectToolForDrops()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);

        // Регистрируем ItemBlock для каждого блока
        ModItems.ITEMS.register("magic_block",
            () -> new BlockItem(MAGIC_BLOCK.get(), new Item.Properties()));
        ModItems.ITEMS.register("glowing_block",
            () -> new BlockItem(GLOWING_BLOCK.get(), new Item.Properties()));
    }
}
