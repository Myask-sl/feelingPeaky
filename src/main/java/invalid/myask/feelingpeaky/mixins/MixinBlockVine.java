package invalid.myask.feelingpeaky.mixins;

import java.util.Random;

import net.minecraft.block.BlockVine;
import net.minecraft.world.World;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(BlockVine.class)
public class MixinBlockVine {
    @Definition(id = "y", local = @Local(argsOnly = true, ordinal = 1, type = int.class))
    @Expression("y > 1")
    @ModifyExpressionValue(method = "updateTick", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean aboveBottom(boolean original, World w, int x, int y, int z, Random random) {
        return y > ((IExpandedWorldOrProvider)w).getWorldMinY() + 1;
    }
    @Definition(id = "y", local = @Local(argsOnly = true, ordinal = 1, type = int.class))
    @Expression("y < 255")
    @ModifyExpressionValue(method = "updateTick", at = @At("MIXINEXTRAS:EXPRESSION"))
    private boolean belowTop(boolean original, World w, int x, int y, int z, Random random) {
        return y < ((IExpandedWorldOrProvider)w).getWorldMaxY();
    }
}
