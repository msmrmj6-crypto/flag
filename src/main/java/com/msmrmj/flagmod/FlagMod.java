package com.msmrmj.flagmod;

import com.msmrmj.flagmod.block.ModBlocks;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/**
 * Mod entry point.
 *
 * Registers all flag blocks and a dedicated "World Flags" creative-mode tab
 * that lists every one of them, exactly as asked for: a separate section in
 * the creative inventory that holds the 15 flag blocks.
 */
public class FlagMod implements ModInitializer {

    public static final String MOD_ID = "flagmod";

    public static final CreativeModeTab FLAGS_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "flags"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.flagmod.flags"))
                    .icon(() -> new ItemStack(ModBlocks.FLAG_SPAIN.asItem()))
                    .displayItems((parameters, output) -> {
                        for (var item : ModBlocks.ALL_BLOCK_ITEMS) {
                            output.accept(item);
                        }
                    })
                    .build()
    );

    @Override
    public void onInitialize() {
        ModBlocks.registerAll();
    }
}
