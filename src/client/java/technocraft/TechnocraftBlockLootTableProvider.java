package technocraft;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.advancements.criterion.EnchantmentPredicate;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import technocraft.blocks.ModBlocks;
import technocraft.items.ModItems;

import java.util.concurrent.CompletableFuture;

public class TechnocraftBlockLootTableProvider extends FabricBlockLootTableProvider {
    protected TechnocraftBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        generateUraniumOreDrops();
        generateVibraniumOreDrops();
    }

    private void generateUraniumOreDrops() {
        add(ModBlocks.URANIUM_ORE, LootTable.lootTable()
                .pool(LootPool.lootPool()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .with(AlternativesEntry.builder(
                                ItemEntry.builder(ModBlocks.URANIUM_ORE)
                                        .conditionally(MatchToolLootCondition.builder(
                                                ItemPredicate.Builder.create()
                                                        .enchantment(new EnchantmentPredicate(
                                                                Registries.ENCHANTMENT.getEntry(Enchantments.SILK_TOUCH),
                                                                NumberRange.IntRange.atLeast(1)
                                                        ))
                                        )),
                                ItemEntry.builder(ModItems.UNSTABLE_URANIUM)
                        ))));
    }

    private void generateVibraniumOreDrops() {
        dropWhenSilkTouch(ModBlocks.VIBRANIUM_ORE);
    }
}