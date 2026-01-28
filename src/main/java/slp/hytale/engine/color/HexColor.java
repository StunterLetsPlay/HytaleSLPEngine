package slp.hytale.engine.color;

import com.hypixel.hytale.server.core.Message;

import java.awt.*;

/**
 * @version 1.0
 * @since 03.07.2021
 */
public class HexColor {

    public static Color UNIFORM_WHITE = Color.decode("#FFFFFF");
    public static Color UNIFORM_GRAY = Color.decode("#9E9E9E");
    public static Color UNIFORM_CYAN = Color.decode("#3DD8FF");
    public static Color UNIFORM_BLUE = Color.decode("#37A3FF");
    public static Color UNIFORM_MAGENTA = Color.decode("#FF00FF");
    public static Color UNIFORM_LAVENDER = Color.decode("#BB88FF");
    public static Color UNIFORM_PURPLE = Color.decode("#9900FF");
    public static Color UNIFORM_DARK_RED = Color.decode("#AA0000");
    public static Color UNIFORM_RED = Color.decode("#FF0000");
    public static Color UNIFORM_BROWN = Color.decode("#7A391B");
    public static Color UNIFORM_ORANGE = Color.decode("#FF6600");
    public static Color UNIFORM_YELLOW = Color.decode("#FFFF00");
    public static Color UNIFORM_TURQOISE = Color.decode("#00FFCC");
    public static Color UNIFORM_GREEN = Color.decode("#00FF00");
    public static Color UNIFORM_DARK_GREEN = Color.decode("#00AA00");

    private String message;

    private boolean bold;
    private FadeMode fadeMode = FadeMode.LEFT_TO_RIGHT;
    private ColorBlendMode blendMode = ColorBlendMode.HUE_SHIFT;

    private String fromHex;
    private String toHex;

    private float fromHue = 0;
    private float toHue = 0;

    private float fromSat = 1;
    private float toSat = 1;

    private float fromBright = 1;
    private float toBright = 1;

    public static HexColor builder(String message) {
        HexColor color = new HexColor();
        color.setMessage(message);
        return color;
    }

    public HexColor setMessage(String message) {
        this.message = message;
        return this;
    }

    public HexColor setBold(){
        this.bold = true;

        return this;
    }

    public HexColor colorDimension(Color start, Color end){
        this.fromHex = String.format("#%02X%02X%02X",
                start.getRed(),
                start.getGreen(),
                start.getBlue());
        this.toHex = String.format("#%02X%02X%02X",
                end.getRed(),
                end.getGreen(),
                end.getBlue());;

        return this;
    }

    public HexColor hexDimension(String start, String end){
        this.fromHex = start;
        this.toHex = end;

        return this;
    }

    public HexColor hueDimension(float start, float end){
        this.fromHue = start;
        this.toHue = end;

        return this;
    }

    public HexColor saturationDimension(float start, float end){
        this.fromSat = start;
        this.toSat = end;

        return this;
    }

    public HexColor brightnessDimension(float start, float end){
        this.fromBright = start;
        this.toBright = end;

        return this;
    }

    public Message convertToFadeMessage(){
        Message msg = Message.empty();

        float[] from = new float[3];
        float[] to = new float[3];

        if (fromHex != null){
            from = hexCodeToHSB(fromHex);
            to = hexCodeToHSB(toHex);
        } else {
            from[0] = fromHue;
            from[1] = fromSat;
            from[2] = fromBright;
            to[0] = toHue;
            to[1] = toSat;
            to[2] = toBright;
        }

        int length = message.length();
        for (int i = 0; i < length; i++) {
            char c = message.charAt(i);
            float[] hsb = interpolateHSB(from, to, (float) i / length);

            msg = msg.insert(Message.raw(Character.toString(c)).color(Color.getHSBColor(hsb[0], hsb[1], hsb[2])).bold(bold));
        }

        return msg;
    }

    public static float[] hexCodeToHSB(String hexCode){
        int r = Integer.valueOf(hexCode.substring(1, 3), 16);
        int g = Integer.valueOf(hexCode.substring(3, 5), 16);
        int b = Integer.valueOf(hexCode.substring(5, 7), 16);

        return Color.RGBtoHSB(r, g, b, null);
    }

    public static float[] interpolateHSB(float[] hsb1, float[] hsb2, float fraction) {
        float h1 = hsb1[0];
        float s1 = hsb1[1];
        float b1 = hsb1[2];

        float h2 = hsb2[0];
        float s2 = hsb2[1];
        float b2 = hsb2[2];
        float hueDiff = h2 - h1;

        if (hueDiff > 0.5f) {
            h1 += 1.0f;
        } else if (hueDiff < -0.5f) {
            h2 += 1.0f;
        }

        float interpolatedHue = h1 + (h2 - h1) * fraction;

        interpolatedHue %= 1.0f;
        if (interpolatedHue < 0.0f) {
            interpolatedHue += 1.0f;
        }

        float interpolatedSaturation = s1 + (s2 - s1) * fraction;
        float interpolatedBrightness = b1 + (b2 - b1) * fraction;

        return new float[]{interpolatedHue, interpolatedSaturation, interpolatedBrightness};
    }

    public static float[] getMiddleOutFadeColor(float[] middleColorHSB, float[] edgeColorHSB, int characterIndex, int totalCharacters) {
        float center = (totalCharacters - 1) / 2.0f;
        float distanceFromCenter = Math.abs(characterIndex - center);

        if (center == 0) {
            return middleColorHSB;
        }

        float fadeFraction = distanceFromCenter / center;
        fadeFraction = Math.max(0.0f, Math.min(1.0f, fadeFraction));

        return interpolateHSB(middleColorHSB, edgeColorHSB, fadeFraction);
    }

}
