package invalid.myask.feelingpeaky.mixins;

import net.minecraft.block.BlockFalling;
import net.minecraft.world.World;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(BlockFalling.class)
public class MixinBlockFalling {
    @Definition(id = "y", local = @Local(argsOnly = true, ordinal = 1, type = int.class))
    @Expression("y > 0")
    @ModifyExpressionValue(method = "func_149830_m", at = @At("MIXINEXTRAS:EXPRESSION"), require = 2)
    private boolean realAboveBottom(boolean original, World w, int x, int y, int z) {
        return y > ((IExpandedWorldOrProvider)w).getWorldMinY();
    }

    @Definition(id = "y", local = @Local(argsOnly = true, ordinal = 1, type = int.class))
    @Expression("y >= 0")
    @ModifyExpressionValue(method = "func_149830_m", at = @At("MIXINEXTRAS:EXPRESSION"), require = 1)
    private boolean aboveBottom(boolean original, World w, int x, int y, int z) {
        return y >= ((IExpandedWorldOrProvider)w).getWorldMinY();
    }
}
