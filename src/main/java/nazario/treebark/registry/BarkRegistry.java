package nazario.treebark.registry;

import nazario.treebark.item.BarkReference;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BarkRegistry {
    public static List<BarkReference> references = new ArrayList<BarkReference>();
    public static void register() {
        HashMap<Identifier, Identifier> ACACIA_BLOCKS = new HashMap<Identifier, Identifier>();
        ACACIA_BLOCKS.put(new Identifier("minecraft:stripped_acacia_log"), new Identifier("minecraft:acacia_log"));
        ACACIA_BLOCKS.put(new Identifier("minecraft:stripped_acacia_wood"), new Identifier("minecraft:acacia_wood"));

        HashMap<Identifier, Identifier> BIRCH_BLOCKS = new HashMap<Identifier, Identifier>();
        BIRCH_BLOCKS.put(new Identifier("minecraft:stripped_birch_log"), new Identifier("minecraft:birch_log"));
        BIRCH_BLOCKS.put(new Identifier("minecraft:stripped_birch_wood"), new Identifier("minecraft:birch_wood"));

        HashMap<Identifier, Identifier> BAMBOO_BLOCKS = new HashMap<Identifier, Identifier>();
        BAMBOO_BLOCKS.put(new Identifier("minecraft:stripped_bamboo_block"), new Identifier("minecraft:bamboo_block"));

        HashMap<Identifier, Identifier> CHERRY_BLOCKS = new HashMap<Identifier, Identifier>();
        CHERRY_BLOCKS.put(new Identifier("minecraft:stripped_cherry_log"), new Identifier("minecraft:cherry_log"));
        CHERRY_BLOCKS.put(new Identifier("minecraft:stripped_cherry_wood"), new Identifier("minecraft:cherry_wood"));

        HashMap<Identifier, Identifier> CRIMSON_BLOCKS = new HashMap<Identifier, Identifier>();
        CRIMSON_BLOCKS.put(new Identifier("minecraft:stripped_crimson_stem"), new Identifier("minecraft:crimson_stem"));
        CRIMSON_BLOCKS.put(new Identifier("minecraft:stripped_crimson_hyphae"), new Identifier("minecraft:crimson_hyphae"));

        HashMap<Identifier, Identifier> DARK_OAK_BLOCKS = new HashMap<Identifier, Identifier>();
        DARK_OAK_BLOCKS.put(new Identifier("minecraft:stripped_dark_oak_log"), new Identifier("minecraft:dark_oak_log"));
        DARK_OAK_BLOCKS.put(new Identifier("minecraft:stripped_dark_oak_wood"), new Identifier("minecraft:dark_oak_wood"));

        HashMap<Identifier, Identifier> JUNGLE_BLOCKS = new HashMap<Identifier, Identifier>();
        JUNGLE_BLOCKS.put(new Identifier("minecraft:stripped_jungle_log"), new Identifier("minecraft:jungle_log"));
        JUNGLE_BLOCKS.put(new Identifier("minecraft:stripped_jungle_wood"), new Identifier("minecraft:jungle_wood"));

        HashMap<Identifier, Identifier> MANGROVE_BLOCKS = new HashMap<Identifier, Identifier>();
        MANGROVE_BLOCKS.put(new Identifier("minecraft:stripped_mangrove_log"), new Identifier("minecraft:mangrove_log"));
        MANGROVE_BLOCKS.put(new Identifier("minecraft:stripped_mangrove_wood"), new Identifier("minecraft:mangrove_wood"));

        HashMap<Identifier, Identifier> OAK_BLOCKS = new HashMap<Identifier, Identifier>();
        OAK_BLOCKS.put(new Identifier("minecraft:stripped_oak_log"), new Identifier("minecraft:oak_log"));
        OAK_BLOCKS.put(new Identifier("minecraft:stripped_oak_wood"), new Identifier("minecraft:oak_wood"));

        HashMap<Identifier, Identifier> SPRUCE_BLOCKS = new HashMap<Identifier, Identifier>();
        SPRUCE_BLOCKS.put(new Identifier("minecraft:stripped_spruce_log"), new Identifier("minecraft:spruce_log"));
        SPRUCE_BLOCKS.put(new Identifier("minecraft:stripped_spruce_wood"), new Identifier("minecraft:spruce_wood"));

        HashMap<Identifier, Identifier> WARPED_BLOCKS = new HashMap<Identifier, Identifier>();
        WARPED_BLOCKS.put(new Identifier("minecraft:stripped_warped_stem"), new Identifier("minecraft:warped_stem"));
        WARPED_BLOCKS.put(new Identifier("minecraft:stripped_warped_hyphae"), new Identifier("minecraft:warped_hyphae"));



        references.add(new BarkReference(ACACIA_BLOCKS, new Identifier("treebark","acacia_bark")));
        references.add(new BarkReference(BAMBOO_BLOCKS, new Identifier("treebark","bamboo_bark")));
        references.add(new BarkReference(BIRCH_BLOCKS, new Identifier("treebark","birch_bark")));
        references.add(new BarkReference(CHERRY_BLOCKS, new Identifier("treebark","cherry_bark")));
        references.add(new BarkReference(CRIMSON_BLOCKS, new Identifier("treebark","crimson_bark")));
        references.add(new BarkReference(DARK_OAK_BLOCKS, new Identifier("treebark","dark_oak_bark")));
        references.add(new BarkReference(JUNGLE_BLOCKS, new Identifier("treebark","jungle_bark")));
        references.add(new BarkReference(MANGROVE_BLOCKS, new Identifier("treebark","mangrove_bark")));
        references.add(new BarkReference(OAK_BLOCKS, new Identifier("treebark","oak_bark")));
        references.add(new BarkReference(SPRUCE_BLOCKS, new Identifier("treebark","spruce_bark")));
        references.add(new BarkReference(WARPED_BLOCKS, new Identifier("treebark","warped_bark")));
    }
}
