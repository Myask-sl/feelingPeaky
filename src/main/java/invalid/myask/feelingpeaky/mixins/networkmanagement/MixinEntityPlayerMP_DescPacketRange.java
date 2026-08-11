package invalid.myask.feelingpeaky.mixins.networkmanagement;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

import com.mojang.authlib.GameProfile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(EntityPlayerMP.class)
public abstract class MixinEntityPlayerMP_DescPacketRange extends EntityPlayer {
    public MixinEntityPlayerMP_DescPacketRange(World p_i45324_1_, GameProfile p_i45324_2_) {
        super(p_i45324_1_, p_i45324_2_);
    }

    @ModifyArgs(method = "onUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/WorldServer;func_147486_a(IIIIII)Ljava/util/List;"))
    private void modifier (Args args) {
        args.set(1, ((IExpandedWorldOrProvider)worldObj).getWorldMinY());
        args.set(4, ((IExpandedWorldOrProvider)worldObj).getWorldMaxY());
    }
}
