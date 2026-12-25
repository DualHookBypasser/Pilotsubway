package com.example.subwaypilot;

import android.graphics.Bitmap;
import android.graphics.Color;

/**
 * Very rough local image sampler.
 * It measures pixel variation in three screen regions; it does NOT identify trains,
 * coins, jumps or slides. Values are diagnostic only and must not drive gameplay.
 */
public final class LaneAnalyzer {
    private LaneAnalyzer() {}

    public static int[] sampleActivity(Bitmap bitmap) {
        int w = bitmap.getWidth(), h = bitmap.getHeight();
        int y0 = (int)(h * 0.35), y1 = (int)(h * 0.72);
        int[] result = new int[3];
        for (int lane = 0; lane < 3; lane++) {
            int x0 = (int)(w * (lane / 3.0 + 0.06));
            int x1 = (int)(w * ((lane + 1) / 3.0 - 0.06));
            long total = 0;
            int count = 0;
            int previous = 0;
            for (int y = y0; y < y1; y += Math.max(1, h / 90)) {
                for (int x = x0; x < x1; x += Math.max(1, w / 60)) {
                    int c = bitmap.getPixel(x, y);
                    int lum = (Color.red(c) * 3 + Color.green(c) * 6 + Color.blue(c)) / 10;
                    if (count > 0) total += Math.abs(lum - previous);
                    previous = lum;
                    count++;
                }
            }
            result[lane] = count == 0 ? 0 : (int)(total / count);
        }
        return result;
    }
}
