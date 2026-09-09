package invalid.myask.feelingpeaky.mixins;

import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.chunk.Chunk;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(World.class)
public abstract class MixinWorld implements IExpandedWorldOrProvider {
    @Shadow
    @Final
    public WorldProvider provider;

    @Shadow
    public abstract Chunk getChunkFromChunkCoords(int p_72964_1_, int p_72964_2_);

    @Shadow
    public abstract Chunk getChunkFromBlockCoords(int p_72938_1_, int p_72938_2_);

    @Override
    public int getWorldMinY() {
        return ((IExpandedWorldOrProvider)provider).getWorldMinY();
    }

    @Override
    public int getWorldMaxY() {
        return ((IExpandedWorldOrProvider)provider).getWorldMaxY();
    }

    @Override
    public int getSubChunkCount() {
        return ((IExpandedWorldOrProvider)provider).getSubChunkCount();
    }

    @Override
    public int getNegativeChunkCount() {
        return ((IExpandedWorldOrProvider)provider).getNegativeChunkCount();
    }

    @Override
    public int getWorldSpawnMaxY() {
        return ((IExpandedWorldOrProvider) provider).getWorldSpawnMaxY();
    }

    @Override
    public int getWorldSpawnMinY() {
        return ((IExpandedWorldOrProvider) provider).getWorldSpawnMinY();
    }

    @Override
    public double getKillPLaneY() {
        return ((IExpandedWorldOrProvider) provider).getKillPLaneY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y >= 0")
    @ModifyExpressionValue(method = {"getBlock",
        "blockExists",
        "getTileEntity"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isInYRangeMin (boolean old, int p_147439_1_, int p_147439_2_, int p_147439_3_) {
        return p_147439_2_ >= getWorldMinY();
    }

    @Definition(id = "yMax", local = @Local(argsOnly = true, type = int.class, ordinal = 4))
    @Expression("yMax >= 0")
    @ModifyExpressionValue(method = {"checkChunksExist"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isInYRangeMinSixArgs (boolean old, int xMin, int yMin, int zMin, int xMax, int yMax, int zMax) {
        return yMax >= getWorldMinY();
    }

    @Definition(id = "yMin", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("yMin < 256")
    @ModifyExpressionValue(method = {"checkChunksExist"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isInYRangeMaxSixArgs (boolean old, int xMin, int yMin, int zMin, int xMax, int yMax, int zMax) {
        return yMin <= getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y < 256")
    @ModifyExpressionValue(method = {"getBlock",
        "blockExists",
        "getTileEntity"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isInYRangeMax (boolean old, int x, int y, int z) {
        return y <= getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y >= 0")
    @ModifyExpressionValue(method = {
            "canBlockFreezeBody",
                "canSnowAtBody"},
    at = @At("MIXINEXTRAS:EXPRESSION"), remap = false)
    private boolean isInYRangeMinUnmappedWithABoolean (boolean old, int x, int y, int z, boolean somethingElse) {
        return y >= getWorldMinY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y < 256")
    @ModifyExpressionValue(method = {
        "canBlockFreezeBody",
        "canSnowAtBody"},
        at = @At("MIXINEXTRAS:EXPRESSION"), remap = false)
    private boolean isInYRangeMaxUnmappedWithABoolean (boolean old, int x, int y, int z, boolean somethingElse) {
        return y <= getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y < 0")
    @ModifyExpressionValue(method = {"setBlock(IIILnet/minecraft/block/Block;II)Z",
        "getBlockMetadata",
        "setBlockMetadataWithNotify",
        "getFullBlockLightValue",
        "getBlockLightValue_do",
        "getSkyBlockTypeBrightness",
        "getSavedLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean belowBottom (boolean old, int x, int y, int z) {
        return y < getWorldMinY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y < 0")
    @ModifyExpressionValue(method = {"getSkyBlockTypeBrightness",
        "getSavedLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean belowBottomLight (boolean old, EnumSkyBlock skyOrBlock, int x, int y, int z) {
        return y < getWorldMinY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y < 0")
    @ModifyExpressionValue(method = "getBlockLightOpacity", remap = false, at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean belowBottomForge (boolean old, int x, int y, int z) {
        return y < getWorldMinY();
    }
    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y >= 256")
    @ModifyExpressionValue(method = "getBlockLightOpacity", remap = false, at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean ottForge (boolean old, int x, int y, int z) {
        return y > getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y >= 256")
    @ModifyExpressionValue(method = {"setBlock(IIILnet/minecraft/block/Block;II)Z",
        "getBlockMetadata",
        "setBlockMetadataWithNotify",
        "getFullBlockLightValue",
        "getBlockLightValue_do",
        "getSkyBlockTypeBrightness",
        "getSavedLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean ott (boolean old, int x, int y, int z) {
        return y > getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y >= 256")
    @ModifyExpressionValue(method = {"getSkyBlockTypeBrightness",
        "getSavedLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean ottLight (boolean old, EnumSkyBlock skyOrBlock, int x, int y, int z) {
        return y > getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y = @(255)")
    @ModifyExpressionValue(method = {
        "getFullBlockLightValue",
        "getBlockLightValue_do",
        "getSavedLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private int att (int old, @Local(argsOnly = true, type = int.class, ordinal = 1) int y) {
        return getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y = @(0)")
    @ModifyExpressionValue(method = {"getSavedLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private int atb (int old, @Local(argsOnly = true, type = int.class, ordinal = 1) int y) {
        return getWorldMinY();
    }

    @ModifyReturnValue(method = "getHeightValue",
        slice =
        @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;chunkExists(II)Z")),
        at = @At(value = "RETURN", ordinal = 0))
    private int getANewHeight(int old) {
        return getWorldMinY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y >= 0")
    @ModifyExpressionValue(method = {"setLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isAboveBottom (boolean old, EnumSkyBlock whichLight, int x, int y, int z, int pN) {
        return y >= getWorldMinY();
    }
    @Definition(id = "y", local = @Local(argsOnly = true, type = int.class, ordinal = 1))
    @Expression("y < 256")
    @ModifyExpressionValue(method = {"setLightValue"},
        at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean isBelowTop (boolean old, EnumSkyBlock whichLight, int x, int y, int z, int pN) {
        return  y <= getWorldMaxY();
    }

    @Definition(id = "k", local = @Local(type = int.class, ordinal = 2))
    @Expression("k > 0")
    @ModifyExpressionValue(method = "getTopSolidOrLiquidBlock", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean anotherOverBottom (boolean old, @Local(ordinal = 2) int k) {
        return k > getWorldMinY();
    }

    @ModifyReturnValue(method = "getTopSolidOrLiquidBlock", at = @At(value = "RETURN", ordinal = 1))
    private int belowMapHeight(int original) {
        return original == -1 ? original : getWorldMinY() - 1;
    }


    @ModifyReturnValue(method = "getChunkHeightMapMinimum", at = @At("RETURN"))
    private int fakedBottom(int old) {
        if (old == 0) {
            return getWorldMinY();
        }
        return old;
    }

    /**
     * Make it not assume y64 exists.
     * @param original 64
     * @return a better assumption
     */
    @ModifyArg(method = "getCollidingBoundingBoxes", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;blockExists(III)Z"), index = 1)
    private int newDefaultY(int original) {
        return getWorldMinY();
    }
}
