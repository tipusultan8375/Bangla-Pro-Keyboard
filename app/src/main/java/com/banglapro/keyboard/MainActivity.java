package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.Context;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputMethodManager;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    private final int BLACK = Color.rgb(12, 12, 12);
    private final int DARK = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BLACK);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(dp(22), dp(35), dp(22), dp(25));

        scroll.addView(main);

        TextView logo = new TextView(this);
        logo.setText("BANGLA PRO");
        logo.setTextColor(GREEN);
        logo.setTextSize(32);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);

        main.addView(logo);

        TextView subtitle = new TextView(this);
        subtitle.setText("PREMIUM KEYBOARD");
        subtitle.setTextColor(WHITE);
        subtitle.setTextSize(13);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, dp(5), 0, dp(30));

        main.addView(subtitle);

        addButton(main, "ENABLE KEYBOARD", () ->
                startActivity(new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)));

        addButton(main, "SELECT KEYBOARD", () -> {
            InputMethodManager imm =
                    (InputMethodManager) getSystemService(
                            Context.INPUT_METHOD_SERVICE);

            if (imm != null) {
                imm.showInputMethodPicker();
            }
        });

        addButton(main, "KEYBOARD SETTINGS", () ->
                startActivity(new Intent(
                        MainActivity.this,
                        KeyboardSettingsActivity.class)));

        TextView infoTitle = new TextView(this);
        infoTitle.setText("DEVELOPER INFORMATION");
        infoTitle.setTextColor(GREEN);
        infoTitle.setTextSize(18);
        infoTitle.setTypeface(null, Typeface.BOLD);
        infoTitle.setPadding(0, dp(35), 0, dp(15));

        main.addView(infoTitle);

        addInfo(main, "Developer", "HM TIPU SULTAN");
        addInfo(main, "Facebook", "@tipusultan8375");
        addInfo(main, "TikTok", "@tipusultan8375");
        addInfo(main, "Location",
                "SHIBCHER-MADARIPUR, DHAKA, BANGLADESH");

        TextView copyright = new TextView(this);
        copyright.setText("© 2026 Bangla Pro Keyboard");
        copyright.setTextColor(Color.GRAY);
        copyright.setGravity(Gravity.CENTER);
        copyright.setPadding(0, dp(35), 0, dp(10));

        main.addView(copyright);

        setContentView(scroll);
    }

    private void addButton(
            LinearLayout parent,
            String text,
            Runnable action) {

        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(BLACK);
        button.setTextSize(15);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);
        button.setBackground(background(GREEN, 16));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, dp(58));

        params.setMargins(0, dp(9), 0, dp(9));

        parent.addView(button, params);

        button.setOnClickListener(v -> action.run());
    }

    private void addInfo(
            LinearLayout parent,
            String title,
            String value) {

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(15), dp(12), dp(15), dp(12));
        box.setBackground(background(DARK, 12));

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextColor(GREEN);
        heading.setTextSize(13);

        TextView detail = new TextView(this);
        detail.setText(value);
        detail.setTextColor(WHITE);
        detail.setTextSize(15);

        box.addView(heading);
        box.addView(detail);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, dp(5), 0, dp(5));

        parent.addView(box, params);
    }

    private GradientDrawable background(
            int color,
            int radius) {

        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));

        return drawable;
    }

    private int dp(int value) {
        return (int) (value *
                getResources().getDisplayMetrics().density);
    }
}
