package com.example.subwaypilot;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(36, 48, 36, 36);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView title = new TextView(this);
        title.setText("SubwayPilot");
        title.setTextSize(28);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("\nنموذج أولي لتحليل شاشة Subway Surfers.\n\n" +
            "هذه النسخة لا تلعب تلقائياً ولا تنفذ سحباً أو ضغطات. " +
            "تجهيز التحليل البصري الدقيق ما زال قيد التطوير.\n\n" +
            "إذا فعّلت خدمة إمكانية الوصول، فهي صلاحية حساسة. راجع README قبل تفعيلها.");
        info.setTextSize(17);
        layout.addView(info);

        Button settings = new Button(this);
        settings.setText("فتح إعدادات إمكانية الوصول");
        settings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        layout.addView(settings);

        setContentView(layout);
    }
}
