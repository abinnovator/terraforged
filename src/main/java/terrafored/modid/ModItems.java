package terrafored.modid;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

import java.util.function.Function;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item OSTRICH_SPAWN_EGG_ITEM = register(
            ModItemIds.OSTRICH_SPAWN_EGG,
            SpawnEggItem::new,
            new Item.Properties().spawnEgg(TerraforgedEntityTypes.OSTRICH)
    );
    public static final Item BAOBAB_FRUIT_ITEM = register(
            ModItemIds.BAOBAB_FRUIT,
            Item::new,
            new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build())
    );
    public static final Item COCONUT = register(
            ModItemIds.COCONUT,
            Item::new,
            new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())
    );

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(creativeTab -> {
            creativeTab.accept(ModItems.OSTRICH_SPAWN_EGG_ITEM);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(creativeTab -> {
            creativeTab.accept(ModItems.BAOBAB_FRUIT_ITEM);
        });

    }


}