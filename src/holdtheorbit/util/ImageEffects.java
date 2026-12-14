package holdtheorbit.util;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.WeakHashMap;

public final class ImageEffects {

    private static final Map<BufferedImage, BufferedImage> WHITE_CACHE = new WeakHashMap<>();

    private ImageEffects() {
    }

    /**
     * A pure-white copy of a sprite with the same shape (alpha kept), used for
     * the short hit flash. Each sprite frame is converted once and cached.
     */
    public static synchronized BufferedImage whiteSilhouette(BufferedImage source) {
        BufferedImage cached = WHITE_CACHE.get(source);
        if (cached != null) {
            return cached;
        }
        int w = source.getWidth();
        int h = source.getHeight();
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int a = (source.getRGB(x, y) >>> 24) & 0xFF;
                out.setRGB(x, y, (a << 24) | 0xFFFFFF);
            }
        }
        WHITE_CACHE.put(source, out);
        return out;
    }

    public static BufferedImage tint(BufferedImage source, Color color) {
        int w = source.getWidth();
        int h = source.getHeight();
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int argb = source.getRGB(x, y);
                int a = (argb >>> 24) & 0xFF;
                int r = (argb >> 16) & 0xFF;
                int g = (argb >> 8) & 0xFF;
                int b = argb & 0xFF;
                int gray = (r * 3 + g * 6 + b) / 10;
                int nr = Math.min(255, gray * color.getRed() / 160);
                int ng = Math.min(255, gray * color.getGreen() / 160);
                int nb = Math.min(255, gray * color.getBlue() / 160);
                out.setRGB(x, y, (a << 24) | (nr << 16) | (ng << 8) | nb);
            }
        }
        return out;
    }

    public static BufferedImage[] tint(BufferedImage[] frames, Color color) {
        BufferedImage[] out = new BufferedImage[frames.length];
        for (int i = 0; i < frames.length; i++) {
            out[i] = tint(frames[i], color);
        }
        return out;
    }
}
