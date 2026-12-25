package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;

public class BanglaKeyboardService extends InputMethodService {

    private int language = 0;
    private LinearLayout root;

    private int dp(float n) {
        return (int)(n * getResources().getDisplayMetrics().density);
    }

    @Override
    public View onCreateInputView() {
        return makeKeyboard();
    }

    private View makeKeyboard() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(5), dp(6), dp(5), dp(6));
        root.setBackgroundColor(Color.rgb(22,22,25));

        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        int keyboardHeight = Math.min(dp(380), (int)(screenHeight * 0.42f));

        root.setLayoutParams(new LinearLayout.LayoutParams(
                -1, keyboardHeight));

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);

        addKey(toolbar, "☰", 1, 42, () -> {});
        addKey(toolbar, "😊", 1, 42, () -> {});
        addKey(toolbar, "GIF", 1, 42, () -> {});
        addKey(toolbar, "⚙", 1, 42, () -> {});
        addKey(toolbar, "🎨", 1, 42, () -> {});

        root.addView(toolbar,
                new LinearLayout.LayoutParams(-1, dp(44)));

        String[][] keys = getKeys();

        for (String[] row : keys) {
            LinearLayout line = new LinearLayout(this);
            line.setGravity(Gravity.CENTER);

            for (String key : row.split(" ")) {
    final String selectedKey = key;
    addKey(line, selectedKey, 1, 48,
            () -> type(selectedKey));
}

            LinearLayout.LayoutParams p =
                    new LinearLayout.LayoutParams(-1, 0, 1);

            p.setMargins(0, dp(2), 0, dp(2));
            root.addView(line, p);
        }

        LinearLayout bottom = new LinearLayout(this);
        bottom.setGravity(Gravity.CENTER);

        addKey(bottom, "?123", 1, 50, () -> {});
        addKey(bottom, "🌐", 1, 50, () -> {
            language = (language + 1) % 3;
            setInputView(makeKeyboard());
        });
        addKey(bottom, "Space", 4, 50, () -> type(" "));
        addKey(bottom, "⌫", 1, 50, () -> backspace());
        addKey(bottom, "↵", 1, 50, () -> type("\n"));

        root.addView(bottom,
                new LinearLayout.LayoutParams(-1, dp(52)));

        return root;
    }

    private String[][] getKeys() {

        if (language == 0) {
            return new String[][] {
                {"ক খ গ ঘ ঙ চ ছ জ ঝ ঞ"},
                {"ট ঠ ড ঢ ণ ত থ দ ধ ন"},
                {"প ফ ব ভ ম য র ল স হ"},
                {"া ি ী ু ূ ে ৈ ো ৌ ং"}
            };
        }

        return new String[][] {
            {"q w e r t y u i o p"},
            {"a s d f g h j k l"},
            {"z x c v b n m"}
        };
    }

    private void addKey(
            LinearLayout parent,
            String text,
            int weight,
            int height,
            Runnable action) {

        TextView key = new TextView(this);
        key.setText(text);
        key.setTextColor(Color.WHITE);
        key.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19);
        key.setTypeface(Typeface.DEFAULT_BOLD);
        key.setGravity(Gravity.CENTER);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(text.equals("↵")
                ? Color.rgb(255,190,0)
                : Color.rgb(62,62,68));
        bg.setCornerRadius(dp(9));

        key.setBackground(bg);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(0, dp(height), weight);

        p.setMargins(dp(2), dp(2), dp(2), dp(2));

        parent.addView(key, p);

        key.setOnClickListener(v -> action.run());
    }

    private void type(String text) {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.commitText(text, 1);
    }

    private void backspace() {
        InputConnection ic = getCurrentInputConnection();
        if (ic != null) ic.deleteSurroundingText(1, 0);
    }
}
