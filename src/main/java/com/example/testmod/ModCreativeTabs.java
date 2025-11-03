package com.example.testmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TestMod.MODID);

    public static final RegistryObject<CreativeModeTab> TEST_MOD_TAB = CREATIVE_MODE_TABS.register("test_mod_tab",
        () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.MAGIC_CRYSTAL.get()))
            .title(Component.translatable("itemGroup.testmod"))
            .displayItems((parameters, output) -> {
                // Добавляем все предметы
                output.accept(ModItems.MAGIC_CRYSTAL.get());
                output.accept(ModItems.GLOWING_DUST.get());
                output.accept(ModItems.MAGIC_STAFF.get());

                // Добавляем блоки
                output.accept(ModBlocks.MAGIC_BLOCK.get());
                output.accept(ModBlocks.GLOWING_BLOCK.get());
            })
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
