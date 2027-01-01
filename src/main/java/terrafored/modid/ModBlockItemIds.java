package terrafored.modid;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
//    Baobab
    public static final BlockItemId BAOBAB_LOG = create("baobab_log");
    public static final BlockItemId BAOBAB_PLANK = create("baobab_plank");
    public static final BlockItemId BAOBAB_DOOR = create("baobab_door");
    public static final BlockItemId BAOBAB_BUTTON = create("baobab_button");
    public static final BlockItemId BAOBAB_TRAPDOOR = create("baobab_trapdoor");
    public static final BlockItemId BAOBAB_LEAVES = create("baobab_leaves");
//    Coconut tree
    public static final BlockItemId COCONUT_TREE_LOG = create("coconut_tree_log");
    public static final BlockItemId COCONUT_TREE_PLANK = create("coconut_tree_plank");
    public static final BlockItemId COCONUT_TREE_DOOR = create("coconut_tree_door");
    public static final BlockItemId COCONUT_TREE_BUTTON = create("coconut_tree_button");
    public static final BlockItemId COCONUT_TREE_TRAPDOOR = create("coconut_tree_trapdoor");
    public static final BlockItemId COCONUT_TREE_LEAVES = create("coconut_tree_leaves");
    private static BlockItemId create(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(Terraforged.MOD_ID, name);
        return BlockItemId.create(id, id);
    }
}
