package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;

public class BanglaKeyboardService extends InputMethodService {

private LinearLayout root;
private float startX, startY;
private final int BG = Color.rgb(24, 25, 30);
private final int KEY = Color.rgb(55, 57, 65);
private final int ACCENT = Color.rgb(255, 190, 30);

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
    root.setBackgroundColor(BG);

    LinearLayout toolbar = new LinearLayout(this);
    toolbar.setGravity(Gravity.CENTER_VERTICAL);

    addKey(toolbar, "☰", 1, 42, () -> {});
    addKey(toolbar, "😊", 1, 42, () -> {});
    addKey(toolbar, "GIF", 1, 42, () -> {});
    addKey(toolbar, "⚙", 1, 42, () -> {});
    addKey(toolbar, "🎨", 1, 42, () -> {});

    root.addView(toolbar,
            new LinearLayout.LayoutParams(-1, dp(44)));

    String[][] keys = {
        {"অ", "আ", "ই", "ঈ", "উ", "ঊ", "ঋ"},
        {"ক", "খ", "গ", "ঘ", "ঙ"},
        {"চ", "ছ", "জ", "ঝ", "ঞ"},
        {"ট", "ঠ", "ড", "ঢ", "ণ"},
        {"ত", "থ", "দ", "ধ", "ন"},
        {"প", "ফ", "ব", "ভ", "ম"},
        {"য", "র", "ল", "শ", "ষ", "স", "হ"},
        {"া", "ি", "ী", "ু", "ূ", "ে", "ৈ"},
        {"ো", "ৌ", "ং", "ঃ", "্", "ঁ"}
    };

    for (String[] row : keys) {

        LinearLayout line = new LinearLayout(this);
        line.setGravity(Gravity.CENTER);

        for (String character : row) {

            addSwipeKey(line, character);
        }

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, 0, 1);

        params.setMargins(0, dp(1), 0, dp(1));

        root.addView(line, params);
    }

    LinearLayout bottom = new LinearLayout(this);
    bottom.setGravity(Gravity.CENTER);

    addKey(bottom, "?123", 1, 48, () -> {});
    addKey(bottom, "🌐", 1, 48, () -> {});
    addKey(bottom, "Space", 4, 48, () -> type(" "));
    addKey(bottom, "⌫", 1, 48, () -> backspace());
    addKey(bottom, "↵", 1, 48, () -> type("\n"));

    root.addView(bottom,
            new LinearLayout.LayoutParams(-1, dp(52)));

    return root;
}

private void addSwipeKey(
        LinearLayout parent, String character) {

    TextView key = new TextView(this);

    key.setText(character);
    key.setTextColor(Color.WHITE);
    key.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22);
    key.setTypeface(Typeface.DEFAULT_BOLD);
    key.setGravity(Gravity.CENTER);

    GradientDrawable bg = new GradientDrawable();
    bg.setColor(KEY);
    bg.setCornerRadius(dp(8));
    key.setBackground(bg);

    LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(0, -1, 1);

    params.setMargins(dp(2), dp(2), dp(2), dp(2));

    parent.addView(key, params);

    key.setOnTouchListener((v, event) -> {

        switch (event.getAction()) {

            case MotionEvent.ACTION_DOWN:
                startX = event.getX();
                startY = event.getY();
                return true;

            case MotionEvent.ACTION_UP:

                float dx = event.getX() - startX;
                float dy = event.getY() - startY;

                float threshold = dp(20);

                if (Math.abs(dx) > threshold ||
                        Math.abs(dy) > threshold) {

                    String alternative = getAlternative(
                            character,
                            dx,
                            dy
                    );

                    type(alternative);

                } else {

                    type(character);
                }

                return true;
        }

        return true;
    });
}

private String getAlternative(
        String character, float dx, float dy) {

    String[][] alternatives = {

        {"ক", "খ", "গ"},
        {"খ", "ক", "ঘ"},
        {"গ", "ঘ", "ক"},
        {"ঘ", "গ", "ঙ"},
        {"চ", "ছ", "জ"},
        {"ছ", "চ", "ঝ"},
        {"জ", "ঝ", "চ"},
        {"ট", "ঠ", "ড"},
        {"ঠ", "ট", "ঢ"},
        {"ড", "ঢ", "ট"},
        {"ত", "থ", "দ"},
        {"থ", "ত", "ধ"},
        {"দ", "ধ", "ত"},
        {"প", "ফ", "ব"},
        {"ফ", "প", "ভ"},
        {"ব", "ভ", "প"},
        {"ম", "ন", "ব"},
        {"স", "শ", "ষ"},
        {"শ", "ষ", "স"},
        {"অ", "আ", "ই"},
        {"আ", "অ", "ঈ"},
        {"া", "ি", "ী"},
        {"ি", "ী", "ু"},
        {"ু", "ূ", "ু"},
        {"ে", "ৈ", "ো"}
    };

    for (String[] item : alternatives) {

        if (item[0].equals(character)) {

            if (Math.abs(dx) > Math.abs(dy)) {
                return dx < 0 ? item[1] : item[2];
            }

            return dy < 0 ? item[1] : item[2];
        }
    }

    return character;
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
    key.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
    key.setTypeface(Typeface.DEFAULT_BOLD);
    key.setGravity(Gravity.CENTER);

    GradientDrawable bg = new GradientDrawable();

    bg.setColor(text.equals("↵") ? ACCENT : KEY);
    bg.setCornerRadius(dp(8));

    key.setBackground(bg);

    LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(0, dp(height), weight);

    params.setMargins(dp(2), dp(2), dp(2), dp(2));

    parent.addView(key, params);

    key.setOnClickListener(v -> action.run());
}

private void type(String text) {

    InputConnection ic = getCurrentInputConnection();

    if (ic != null) {
        ic.commitText(text, 1);
    }
}

private void backspace() {

    InputConnection ic = getCurrentInputConnection();

    if (ic != null) {
        ic.deleteSurroundingText(1, 0);
    }
}

}
