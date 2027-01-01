package terrafored.modid;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;


// Feature for the oasis biome found in the middle of the deserts biome. Not really a biome anymore ig?

public class OasisFeature extends Feature<NoneFeatureConfiguration> {
    public OasisFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        // TODO: Implement the logic for placing the oasis
        WorldGenLevel world = context.level();
        BlockPos origin = context.origin();
        BlockPos ground = origin.below();
        if (!world.getFluidState(origin).isEmpty()
                || !world.getBlockState(ground).isFaceSturdy(world, ground, Direction.UP)) {
            return false;
        }
        int radius = 4; // Radius of the water body in the middle
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                if (x * x + z * z <= radius * radius) {
                    // Place the water block
                    BlockPos pos = origin.offset(x, 0, z);
                    world.setBlock(pos, Blocks.WATER.defaultBlockState(), Block.UPDATE_CLIENTS);
                }
            }
        }
        return true;
    }
}
