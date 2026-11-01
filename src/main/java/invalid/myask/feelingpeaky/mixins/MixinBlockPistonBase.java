package invalid.myask.feelingpeaky.mixins;

import net.minecraft.block.BlockPistonBase;
import net.minecraft.world.World;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(BlockPistonBase.class)
public class MixinBlockPistonBase {
    @Definition(id = "y", local = @Local(argsOnly = false, ordinal = 5, type = int.class))
    @Expression("y <= 0")
    @ModifyExpressionValue(method = "canExtend", at = @At("MIXINEXTRAS:EXPRESSION"))
    private static boolean aboveBottoms(boolean original, World w, int x, int y, int z, int dir,
                                @Local(argsOnly = false, ordinal = 5, type = int.class)
                                int checkY) {
        return checkY <= ((IExpandedWorldOrProvider)w).getWorldMinY();
    }
    @Definition(id = "y", local = @Local(argsOnly = false, ordinal = 5, type = int.class))
    @Expression("y > ?")
    @ModifyExpressionValue(method = "canExtend", at = @At("MIXINEXTRAS:EXPRESSION"))
    private static boolean belowTops(boolean original, World w, int x, int y, int z, int dir,
                             @Local(argsOnly = false, ordinal = 5, type = int.class)
                             int checkY) {
        return checkY > ((IExpandedWorldOrProvider)w).getWorldMaxY();
    }

    @Definition(id = "y", local = @Local(argsOnly = false, ordinal = 5, type = int.class))
    @Expression("y <= 0")
    @ModifyExpressionValue(method = "tryExtend", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean aboveBottom(boolean original, World w, int x, int y, int z, int dir,
                                @Local(argsOnly = false, ordinal = 5, type = int.class)
                                int checkY) {
        return checkY <= ((IExpandedWorldOrProvider)w).getWorldMinY();
    }
    @Definition(id = "y", local = @Local(argsOnly = false, ordinal = 5, type = int.class))
    @Expression("y > ?")
    @ModifyExpressionValue(method = "tryExtend", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean belowTop(boolean original, World w, int x, int y, int z, int dir,
                             @Local(argsOnly = false, ordinal = 5, type = int.class)
                             int checkY) {
        return checkY > ((IExpandedWorldOrProvider)w).getWorldMaxY();
    }
}
