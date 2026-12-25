package com.example.subwaypilot;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService.ScreenshotResult;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.accessibility.AccessibilityEvent;
import android.util.Log;

import java.util.concurrent.Executor;

public class ScreenReaderService extends AccessibilityService {
    private static final String TAG = "SubwayPilot";
    private final Executor mainExecutor = command -> new Handler(Looper.getMainLooper()).post(command);

    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { }

    // Called only by Android after the user explicitly enables the service.
    // This prototype does not continuously capture or upload screen contents.
    public void captureOneFrameForLocalAnalysis() {
        if (Build.VERSION.SDK_INT < 30) return;
        takeScreenshot(Display.DEFAULT_DISPLAY, mainExecutor, new TakeScreenshotCallback() {
            @Override public void onSuccess(ScreenshotResult result) {
                HardwareBuffer buffer = result.getHardwareBuffer();
                Bitmap wrapped = Bitmap.wrapHardwareBuffer(buffer, result.getColorSpace());
                if (wrapped != null) {
                    Bitmap copy = wrapped.copy(Bitmap.Config.ARGB_8888, false);
                    int[] activity = LaneAnalyzer.sampleActivity(copy);
                    Log.i(TAG, "Visual activity L/C/R: " +
                        activity[0] + "/" + activity[1] + "/" + activity[2]);
                    copy.recycle();
                    wrapped.recycle();
                }
                buffer.close();
            }
            @Override public void onFailure(int errorCode) {
                Log.w(TAG, "Screenshot failed: " + errorCode);
            }
        });
    }
}
