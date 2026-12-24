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

    private LinearLayout keyboard;
    private int language = 0;

    private final String[][] layouts = {
        {"qwertyuiop", "asdfghjkl", "zxcvbnm"},
        {"কখগঘঙচছজঝঞ", "টঠডঢণতথদধন", "পফবভমযরলস"},
        {"qwertyuiop", "asdfghjkl", "zxcvbnm"}
    };

    @Override
    public View onCreateInputView() {
        return createKeyboard();
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private View createKeyboard() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setPadding(dp(4), dp(5), dp(4), dp(5));
        keyboard.setBackgroundColor(Color.rgb(25, 25, 25));

        keyboard.setLayoutParams(new LinearLayout.LayoutParams(
            -1, dp(270)
        ));

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setOrientation(LinearLayout.HORIZONTAL);

        addButton(toolbar, "🌐", 1, () -> {
            language = (language + 1) % 3;
            setInputView(createKeyboard());
        });

        String languageName = language == 0 ? "বাংলা" :
                              language == 1 ? "English" : "Italiano";

        addButton(toolbar, languageName, 3, null);
        addButton(toolbar, "⌫", 1, () -> deleteText());

        keyboard.addView(toolbar,
            new LinearLayout.LayoutParams(-1, dp(42)));

        for (String row : layouts[language]) {
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);

            for (char c : row.toCharArray()) {
                String letter = String.valueOf(c);

                addButton(line, letter, 1, () -> typeText(letter));
            }

            keyboard.addView(line,
                new LinearLayout.LayoutParams( -1, 0, 1));
        }

        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.HORIZONTAL);

        addButton(bottom, "?123", 1, () -> typeText("123"));
        addButton(bottom, ",", 1, () -> typeText(","));
        addButton(bottom, "Space", 4, () -> typeText(" "));
        addButton(bottom, ".", 1, () -> typeText("."));
        addButton(bottom, "↵", 1, () -> typeText("\n"));

        keyboard.addView(bottom,
            new LinearLayout.LayoutParams(-1, 0, 1));

        return keyboard;
    }

    private void addButton(LinearLayout parent, String text,
                           int weight, Runnable action) {

        TextView button = new TextView(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19);
        button.setGravity(Gravity.CENTER);
        button.setTypeface(Typeface.DEFAULT_BOLD);

        GradientDrawable shape = new GradientDrawable();
        shape.setColor(text.equals("↵")
            ? Color.rgb(255, 190, 0)
            : Color.rgb(65, 65, 65));
        shape.setCornerRadius(dp(7));
        button.setBackground(shape);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(0, -1, weight);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));
        parent.addView(button, params);

        if (action != null) {
            button.setOnClickListener(v -> action.run());
        }
    }

    private void typeText(String text) {
        InputConnection ic = getCurrentInputConnection();

        if (ic != null) {
            ic.commitText(text, 1);
        }
    }

    private void deleteText() {
        InputConnection ic = getCurrentInputConnection();

        if (ic != null) {
            ic.deleteSurroundingText(1, 0);
        }
    }
}
