package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.SeekBar;
import android.widget.ScrollView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.SharedPreferences;

public class BanglaKeyboardService extends InputMethodService {

private int page = 0;
private LinearLayout root;
private boolean settingsOpen = false;

private int keyboardHeightPercent = 33;
private int keyFontSize = 22;
private int keySpacing = 2;

private final String[][][] layouts = {
    {
        {"ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ঞ"},
        {"ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন"},
        {"প","ফ","ব","ভ","ম","য","র","ল","শ","ষ"},
        {"স","হ","ড়","ঢ়","য়","ৎ","ং","ঃ","ঁ","্"}
    },
    {
        {"q","w","e","r","t","y","u","i","o","p"},
        {"a","s","d","f","g","h","j","k","l"},
        {"z","x","c","v","b","n","m"}
    },
    {
        {"অ","আ","ই","ঈ","উ","ঊ","ঋ"},
        {"া","ি","ী","ু","ূ","ৃ","ে","ৈ"},
        {"ো","ৌ","ং","ঃ","ঁ","্","ৎ"}
    }
};

private int dp(float n) {
    return (int)(n * getResources()
            .getDisplayMetrics().density);
}

private void loadSettings() {
    SharedPreferences prefs =
            getSharedPreferences("keyboard_settings", MODE_PRIVATE);

    keyboardHeightPercent =
            prefs.getInt("height", 33);

    keyFontSize =
            prefs.getInt("font", 22);

    keySpacing =
            prefs.getInt("spacing", 2);
}

private void saveSettings() {
    getSharedPreferences(
            "keyboard_settings", MODE_PRIVATE)
            .edit()
            .putInt("height", keyboardHeightPercent)
            .putInt("font", keyFontSize)
            .putInt("spacing", keySpacing)
            .apply();
}

@Override
public View onCreateInputView() {
    loadSettings();
    return createKeyboard();
}

private View createKeyboard() {

    root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setPadding(dp(4),dp(5),dp(4),dp(5));
    root.setBackgroundColor(Color.rgb(25,26,31));

    int screenHeight = getResources()
            .getDisplayMetrics().heightPixels;

    int height = (int)(
            screenHeight * keyboardHeightPercent / 100f);

    root.setLayoutParams(
            new LinearLayout.LayoutParams(-1,height));

    // Toolbar

    LinearLayout toolbar = new LinearLayout(this);
    toolbar.setGravity(Gravity.CENTER_VERTICAL);

    TextView title = new TextView(this);
    title.setText("Bangla Pro  •  " +
            (page == 0 ? "বাংলা" :
            page == 1 ? "English" : "কার ও স্বরবর্ণ"));

    title.setTextColor(Color.WHITE);
    title.setTextSize(17);
    title.setGravity(Gravity.CENTER);

    toolbar.addView(title,
            new LinearLayout.LayoutParams(0,dp(40),1));

    addButton(toolbar,"⚙",1,() -> {
        settingsOpen = !settingsOpen;
        setInputView(createKeyboard());
    });

    root.addView(toolbar,
            new LinearLayout.LayoutParams(-1,dp(42)));

    if(settingsOpen) {
        createSettings();
    } else {
        createKeys();
    }

    return root;
}

// Keyboard keys

private void createKeys() {

    for(String[] row : layouts[page]) {

        LinearLayout line = new LinearLayout(this);
        line.setGravity(Gravity.CENTER);

        for(String letter : row) {
            addButton(line,letter,1,
                    () -> type(letter));
        }

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1,0,1);

        params.setMargins(0,dp(1),0,dp(1));
        root.addView(line,params);
    }

    LinearLayout bottom = new LinearLayout(this);
    bottom.setGravity(Gravity.CENTER);

    addButton(bottom,"?123",1,() -> {
        page = 2;
        setInputView(createKeyboard());
    });

    addButton(bottom,"🌐",1,() -> {
        page = (page + 1) % 3;
        setInputView(createKeyboard());
    });

    addButton(bottom,"Space",3,() -> type(" "));

    addButton(bottom,"⌫",1,() -> backspace());

    addButton(bottom,"↵",1,() -> type("\n"));

    root.addView(bottom,
            new LinearLayout.LayoutParams(-1,dp(50)));
}

// Custom Settings

private void createSettings() {

    ScrollView scroll = new ScrollView(this);

    LinearLayout panel = new LinearLayout(this);
    panel.setOrientation(LinearLayout.VERTICAL);
    panel.setPadding(dp(12),dp(8),dp(12),dp(8));

    scroll.addView(panel);

    addSetting(panel,
            "Keyboard Height: " + keyboardHeightPercent + "%",
            25,60,keyboardHeightPercent,
            value -> {
                keyboardHeightPercent = value;
                saveSettings();

                int h = (int)(
                        getResources().getDisplayMetrics().heightPixels
                        * value / 100f);

                root.setLayoutParams(
                        new LinearLayout.LayoutParams(-1,h));
            });

    addSetting(panel,
            "Font Size: " + keyFontSize,
            14,30,keyFontSize,
            value -> {
                keyFontSize = value;
                saveSettings();
            });

    addSetting(panel,
            "Key Spacing: " + keySpacing,
            0,8,keySpacing,
            value -> {
                keySpacing = value;
                saveSettings();
            });

    TextView back = new TextView(this);
    back.setText("✓  Save & Back");
    back.setTextColor(Color.WHITE);
    back.setTextSize(18);
    back.setGravity(Gravity.CENTER);
    back.setPadding(0,dp(12),0,dp(12));

    back.setBackgroundColor(Color.rgb(50,130,80));

    back.setOnClickListener(v -> {
        settingsOpen = false;
        setInputView(createKeyboard());
    });

    panel.addView(back,
            new LinearLayout.LayoutParams(-1,dp(48)));

    root.addView(scroll,
            new LinearLayout.LayoutParams(-1,0,1));
}

private interface SettingChange {
    void onChange(int value);
}

private void addSetting(
        LinearLayout parent,
        String label,
        int min,
        int max,
        int current,
        SettingChange change) {

    TextView heading = new TextView(this);
    heading.setText(label);
    heading.setTextColor(Color.WHITE);
    heading.setTextSize(16);

    parent.addView(heading);

    SeekBar seek = new SeekBar(this);
    seek.setMax(max-min);
    seek.setProgress(current-min);

    parent.addView(seek,
            new LinearLayout.LayoutParams(-1,dp(45)));

    seek.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {

        @Override
        public void onProgressChanged(
                SeekBar bar,int progress,boolean user) {

            int value = min + progress;

            heading.setText(
                    label.substring(0,label.indexOf(":")+1)
                    + " " + value);

            if(user) change.onChange(value);
        }

        @Override
        public void onStartTrackingTouch(SeekBar bar) {}

        @Override
        public void onStopTrackingTouch(SeekBar bar) {
            if(keyFontSize != 0) {
                // Apply updated settings
                saveSettings();
            }
        }
    });
}

// Button design

private void addButton(
        LinearLayout parent,
        String text,
        int weight,
        Runnable action) {

    TextView key = new TextView(this);

    key.setText(text);
    key.setTextColor(Color.WHITE);
    key.setTextSize(text.length() > 5 ? 15 : keyFontSize);
    key.setTypeface(Typeface.DEFAULT_BOLD);
    key.setGravity(Gravity.CENTER);

    GradientDrawable bg = new GradientDrawable();

    bg.setColor(text.equals("↵")
            ? Color.rgb(255,185,20)
            : Color.rgb(60,62,70));

    bg.setCornerRadius(dp(8));

    key.setBackground(bg);

    LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(0,-1,weight);

    params.setMargins(
            dp(keySpacing),
            dp(keySpacing),
            dp(keySpacing),
            dp(keySpacing));

    parent.addView(key,params);

    key.setOnClickListener(v -> action.run());
}

// Typing

private void type(String text) {
    InputConnection ic = getCurrentInputConnection();

    if(ic != null) {
        ic.commitText(text,1);
    }
}

private void backspace() {
    InputConnection ic = getCurrentInputConnection();

    if(ic != null) {
        ic.deleteSurroundingText(1,0);
    }
}

}
