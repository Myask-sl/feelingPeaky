package invalid.myask.feelingpeaky.mixins;

import net.minecraft.block.BlockDragonEgg;
import net.minecraft.world.World;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(BlockDragonEgg.class)
public class MixinBlockDragonEgg_floorOut {
    @Definition(id = "y", local = @Local(argsOnly = true, ordinal = 1, type = int.class))
    @Expression("y > 0")
    @ModifyExpressionValue(method = "func_150018_e", at = @At("MIXINEXTRAS:EXPRESSION"), require = 2)
    private boolean realAboveBottom(boolean original, World w, int x, int y, int z) {
        return y > ((IExpandedWorldOrProvider)w).getWorldMinY();
    }
    @Definition(id = "y", local = @Local(argsOnly = true, ordinal = 1, type = int.class))
    @Expression("y >= 0")
    @ModifyExpressionValue(method = "func_150018_e", at = @At("MIXINEXTRAS:EXPRESSION"), require = 1)
    private boolean aboveBottom(boolean original, World w, int x, int y, int z) {
        return y >= ((IExpandedWorldOrProvider)w).getWorldMinY();
    }
}
