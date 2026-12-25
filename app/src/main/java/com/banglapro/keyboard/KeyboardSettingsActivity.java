package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.SeekBar;
import android.widget.Toast;

public class KeyboardSettingsActivity extends Activity {

    private final int BLACK = Color.rgb(12, 12, 12);
    private final int DARK = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private TextView heightValue;
    private SeekBar heightSlider;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences(
                "BanglaProSettings", MODE_PRIVATE);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(dp(22), dp(30), dp(22), dp(25));
        main.setBackgroundColor(BLACK);

        TextView title = new TextView(this);
        title.setText("KEYBOARD SETTINGS");
        title.setTextColor(GREEN);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);

        main.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Customize your keyboard experience");
        subtitle.setTextColor(WHITE);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, dp(8), 0, dp(30));

        main.addView(subtitle);

        addSection(main, "KEYBOARD HEIGHT");

        heightValue = new TextView(this);
        heightValue.setTextColor(GREEN);
        heightValue.setTextSize(23);
        heightValue.setGravity(Gravity.CENTER);
        heightValue.setTypeface(null, Typeface.BOLD);
        heightValue.setPadding(0, dp(15), 0, dp(15));

        main.addView(heightValue);

        heightSlider = new SeekBar(this);
        heightSlider.setMax(70);
        heightSlider.setProgress(
                preferences.getInt("keyboard_height", 133) - 100);
        heightSlider.setProgressTintList(
                android.content.res.ColorStateList.valueOf(GREEN));
        heightSlider.setThumbTintList(
                android.content.res.ColorStateList.valueOf(GREEN));

        main.addView(heightSlider);

        heightSlider.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

            @Override
            public void onProgressChanged(
                    SeekBar seekBar,
                    int progress,
                    boolean fromUser) {

                int height = 100 + progress;
                heightValue.setText(height + "%");

                if (fromUser) {
                    preferences.edit()
                            .putInt("keyboard_height", height)
                            .apply();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        addSection(main, "QUICK HEIGHT PRESETS");

        addPreset(main, "SMALL", 110);
        addPreset(main, "MEDIUM", 120);
        addPreset(main, "LARGE", 133);
        addPreset(main, "EXTRA LARGE", 150);

        TextView note = new TextView(this);
        note.setText(
                "Default height: 133%\n" +
                "Keyboard letters remain at normal size.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(13);
        note.setPadding(0, dp(30), 0, dp(10));

        main.addView(note);

        setContentView(main);

        heightValue.setText(
                preferences.getInt("keyboard_height", 133) + "%");
    }

    private void addSection(LinearLayout parent, String text) {
        TextView heading = new TextView(this);
        heading.setText(text);
        heading.setTextColor(GREEN);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);
        heading.setPadding(0, dp(20), 0, dp(10));

        parent.addView(heading);
    }

    private void addPreset(
            LinearLayout parent,
            String label,
            int height) {

        TextView button = new TextView(this);
        button.setText(label + "  -  " + height + "%");
        button.setTextColor(WHITE);
        button.setTextSize(15);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 12));
        button.setPadding(0, dp(15), 0, dp(15));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, dp(6), 0, dp(6));

        parent.addView(button, params);

        button.setOnClickListener(v -> {
            heightSlider.setProgress(height - 100);

            preferences.edit()
                    .putInt("keyboard_height", height)
                    .apply();

            heightValue.setText(height + "%");

            Toast.makeText(
                    this,
                    label + " selected",
                    Toast.LENGTH_SHORT).show();
        });
    }

    private GradientDrawable background(int color, int radius) {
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
