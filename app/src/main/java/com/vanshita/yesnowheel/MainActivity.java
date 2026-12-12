package com.vanshita.yesnowheel;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    private float angle;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(0xFFF0EEE7);
        root.setPadding(48, 48, 48, 48);

        ImageView wheel = new ImageView(this);
        wheel.setAdjustViewBounds(true);
        wheel.setImageBitmap(Wheel.draw(this, 0, "TAP TO ASK"));
        root.addView(wheel, new LinearLayout.LayoutParams(-1, -2));

        ValueAnimator animator = ValueAnimator.ofFloat(0, 1).setDuration(Spin.DURATION);
        animator.setInterpolator(t -> t);
        wheel.setOnClickListener(view -> {
            if (animator.isRunning()) return;
            Spin spin = new Spin(angle);
            animator.removeAllUpdateListeners();
            animator.addUpdateListener(a -> {
                float t = a.getAnimatedFraction();
                angle = spin.angle(t);
                wheel.setImageBitmap(Wheel.draw(this, angle, t < 1 ? "HMM..." : spin.result));
            });
            animator.start();
        });

        Button add = new Button(this);
        add.setText("Add widget to home screen");
        add.setOnClickListener(view -> {
            AppWidgetManager m = getSystemService(AppWidgetManager.class);
            if (m.isRequestPinAppWidgetSupported()) {
                m.requestPinAppWidget(new ComponentName(this, WheelWidget.class), null, null);
            } else {
                Toast.makeText(this, "Long-press your home screen, then choose Widgets",
                        Toast.LENGTH_LONG).show();
            }
        });
        root.addView(add);
        setContentView(root);
    }
}
