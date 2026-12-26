package invalid.myask.feelingpeaky.util;

public abstract class SecondYByteUtil {
    public static byte secondByte(int y) {
        boolean outThere = false, negative = false;
        if (y < 0 || y > 255) {
            outThere = true;
            negative = (y < 0);
        }
        return (byte) ((outThere ? 1 : 0) | (negative ? 2 : 0));
    }

    public static int recoverSecond(byte y2) {
        int result = 0;
        if ((y2 & 1) == 1) result += 256;
        if ((y2 & 2) == 2) result -= 512;
        return result;
    }
}
