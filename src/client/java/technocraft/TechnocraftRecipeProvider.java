package technocraft;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import technocraft.items.ModItems;

public class TechnocraftRecipeProvider extends FabricRecipeProvider {
    public TechnocraftRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                shapeless(RecipeCategory.MISC, ModItems.SUSPICIOUS_SUBSTANCE) // You can also specify an int to produce more than one
                        .requires(Items.WATER_BUCKET)
                        .requires(Items.NETHERITE_SHOVEL)
                        .requires(ModItems.UNSTABLE_URANIUM)
                        .unlockedBy(getHasName(ModItems.UNSTABLE_URANIUM), has(ModItems.UNSTABLE_URANIUM))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "TechnocraftRecipeProvider";
    }
}