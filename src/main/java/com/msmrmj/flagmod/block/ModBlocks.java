package com.msmrmj.flagmod.block;

import com.msmrmj.flagmod.FlagMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;

/**
 * All 15 flag blocks.
 *
 * Each one is a full, solid, ordinary block (NOT a thin banner/carpet-style
 * block): it behaves and renders like any normal building block (stone,
 * wool, terracotta, ...), just with a country's flag printed on all six
 * faces. They live in their own "World Flags" creative tab (see FlagMod).
 */
public final class ModBlocks {

    private ModBlocks() {
    }

    public static final List<Block> ALL_BLOCKS = new ArrayList<>();
    public static final List<Item> ALL_BLOCK_ITEMS = new ArrayList<>();

    public static final Block FLAG_SPAIN = register("flag_spain");
    public static final Block FLAG_ALGERIA = register("flag_algeria");
    public static final Block FLAG_PORTUGAL = register("flag_portugal");
    public static final Block FLAG_FRANCE = register("flag_france");
    public static final Block FLAG_YEMEN = register("flag_yemen");
    public static final Block FLAG_IRAN = register("flag_iran");
    public static final Block FLAG_RUSSIA = register("flag_russia");
    public static final Block FLAG_CHINA = register("flag_china");
    public static final Block FLAG_NETHERLANDS = register("flag_netherlands");
    public static final Block FLAG_GERMANY = register("flag_germany");
    public static final Block FLAG_ENGLAND = register("flag_england");
    public static final Block FLAG_MEXICO = register("flag_mexico");
    public static final Block FLAG_BELGIUM = register("flag_belgium");
    public static final Block FLAG_EGYPT = register("flag_egypt");
    public static final Block FLAG_IRAQ = register("flag_iraq");

    private static Block register(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(FlagMod.MOD_ID, name);

        Block block = new Block(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, id))
                .mapColor(MapColor.COLOR_RED)
                .strength(2.0f, 6.0f)
                .sound(SoundType.WOOL)
        );
        Registry.register(BuiltInRegistries.BLOCK, id, block);

        BlockItem item = new BlockItem(block, new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix());
        Registry.register(BuiltInRegistries.ITEM, id, item);

        ALL_BLOCKS.add(block);
        ALL_BLOCK_ITEMS.add(item);
        return block;
    }

    /**
     * Just needs to be called once so the static initializers above run and
     * every block/item actually gets registered.
     */
    public static void registerAll() {
    }
}
