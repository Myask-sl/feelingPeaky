package invalid.myask.feelingpeaky.mixins.networkmanagement;

import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import invalid.myask.feelingpeaky.util.SecondYByteUtil;

@Mixin(C08PacketPlayerBlockPlacement.class)
public class MixinC08Packet {
    @Shadow
    private int field_149581_b;

    @Inject(method = "writePacketData", at=@At("TAIL"))
    private void sendBits(PacketBuffer data, CallbackInfo ci) {
        data.writeByte(SecondYByteUtil.secondByte(field_149581_b));
    }
    @Inject(method = "readPacketData", at=@At("TAIL"))
    private void addBackBits(PacketBuffer data, CallbackInfo ci) {
        field_149581_b += SecondYByteUtil.recoverSecond(data.readByte());
    }
}
