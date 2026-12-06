package com.alpha.prank;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.Color;
import android.util.TypedValue;
import android.os.Handler;
import android.os.Looper;

public class MainActivity extends Activity {

    private TextView tvTerminal;
    private Vibrator vibrator;
    private boolean isRunning = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.BLACK);
        layout.setPadding(30, 30, 30, 30);

        ScrollView scrollView = new ScrollView(this);
        tvTerminal = new TextView(this);
        tvTerminal.setTextColor(Color.GREEN);
        tvTerminal.setTypeface(android.graphics.Typeface.MONOSPACE);
        tvTerminal.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
        tvTerminal.setText("System Hacked!\n\n");
        
        scrollView.addView(tvTerminal);
        
        Button btnExit = new Button(this);
        btnExit.setText("Stop Prank");
        btnExit.setOnClickListener(v -> {
            isRunning = false;
            if (vibrator != null) vibrator.cancel();
            finish();
        });

        layout.addView(scrollView, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));
        layout.addView(btnExit, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        setContentView(layout);

        vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
        startPrank();
    }

    private void startPrank() {
        String[] hackerLines = {
            "[ALPHA] Bypassing firewall... OK",
            "[ALPHA] Injecting payload... OK",
            "[ALPHA] Escalating privileges... OK",
            "[ALPHA] Accessing user files... OK",
            "[ALPHA] Copying 10GB of memes... OK",
            "[ALPHA] Encrypting nothing :)... OK",
            "[ALPHA] Just kidding! This is a prank.",
            "[ALPHA] Have a nice day, Boss."
        };

        Handler handler = new Handler(Looper.getMainLooper());

        Runnable runnable = new Runnable() {
            int index = 0;
            @Override
            public void run() {
                if (!isRunning) return;

                if (index < hackerLines.length) {
                    tvTerminal.append(hackerLines[index] + "\n");
                    vibratePhone(100);
                    index++;
                    handler.postDelayed(this, 800);
                } else {
                    tvTerminal.append("\n[ALPHA] Closing in 5s...\n");
                    handler.postDelayed(() -> {
                        if (isRunning) finish();
                    }, 5000);
                }
            }
        };

        handler.postDelayed(runnable, 1000);
    }

    private void vibratePhone(long ms) {
        if (vibrator == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            vibrator.vibrate(ms);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        isRunning = false;
        if (vibrator != null) vibrator.cancel();
    }
}
