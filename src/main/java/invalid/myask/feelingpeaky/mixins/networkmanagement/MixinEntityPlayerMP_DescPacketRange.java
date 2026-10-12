package invalid.myask.feelingpeaky.mixins.networkmanagement;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

import com.mojang.authlib.GameProfile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import invalid.myask.feelingpeaky.ducks.IExpandedWorldOrProvider;

@Mixin(EntityPlayerMP.class)
public abstract class MixinEntityPlayerMP_DescPacketRange extends EntityPlayer {
    public MixinEntityPlayerMP_DescPacketRange(World p_i45324_1_, GameProfile p_i45324_2_) {
        super(p_i45324_1_, p_i45324_2_);
    }

    @ModifyArg(method = "onUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/WorldServer;func_147486_a(IIIIII)Ljava/util/List;")
        , index = 1)
    private int newmin (int old) {
        return ((IExpandedWorldOrProvider)worldObj).getWorldMinY();
    }

    @ModifyArg(method = "onUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/WorldServer;func_147486_a(IIIIII)Ljava/util/List;")
        , index = 4)
    private int newmax (int old) {
        return ((IExpandedWorldOrProvider)worldObj).getWorldMaxY();
    }
}
