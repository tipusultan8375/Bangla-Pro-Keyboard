package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.SharedPreferences;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;

public class BanglaKeyboardService extends InputMethodService {

    private final int BLACK = Color.rgb(12, 12, 12);
    private final int DARK = Color.rgb(38, 38, 38);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private LinearLayout keyboard;
    private boolean englishMode = false;
    private boolean symbolMode = false;

    private int keyboardHeight = 133;

    private final String[][] banglaRows = {
            {"অ", "আ", "ই", "ঈ", "উ", "ঊ", "এ", "ঐ"},
            {"ক", "খ", "গ", "ঘ", "চ", "ছ", "জ", "ঝ"},
            {"ট", "ঠ", "ড", "ঢ", "ত", "থ", "দ", "ধ"}
    };

    private final String[][] englishRows = {
            {"q", "w", "e", "r", "t", "y", "u", "i", "o", "p"},
            {"a", "s", "d", "f", "g", "h", "j", "k", "l"},
            {"z", "x", "c", "v", "b", "n", "m"}
    };

    private final String[][] symbolRows = {
            {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"},
            {"@", "#", "$", "%", "&", "-", "+", "(", ")"},
            {"*", "\"", "'", ":", ";", "!", "?", "/"}
    };

    @Override
    public View onCreateInputView() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setBackgroundColor(BLACK);

        refreshHeight();
        buildKeyboard();

        return keyboard;
    }

    private void refreshHeight() {
        SharedPreferences prefs =
                getSharedPreferences("BanglaProSettings", MODE_PRIVATE);

        keyboardHeight = prefs.getInt("keyboard_height", 133);

        if (keyboardHeight < 100 || keyboardHeight > 170) {
            keyboardHeight = 133;
        }

        int screenHeight = getResources()
                .getDisplayMetrics().heightPixels;

        int baseHeight = (int) (screenHeight * 0.32f);

        int totalHeight = (int) (
                baseHeight * keyboardHeight / 100f);

        keyboard.setLayoutParams(
                new android.view.ViewGroup.LayoutParams(
                        -1, totalHeight));
    }

    private void buildKeyboard() {

        keyboard.removeAllViews();

        addToolbar();

        String[][] rows;

        if (symbolMode) {
            rows = symbolRows;
        } else if (englishMode) {
            rows = englishRows;
        } else {
            rows = banglaRows;
        }

        for (String[] row : rows) {
            addKeyRow(row);
        }

        addBottomRow();
    }

    private void addToolbar() {

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);
        toolbar.setPadding(dp(4), dp(3), dp(4), dp(3));

        addToolbarButton(toolbar, "☷", () -> {
            symbolMode = !symbolMode;
            buildKeyboard();
        });

        addToolbarButton(toolbar,
                englishMode ? "বাংলা" : "EN",
                () -> {
                    englishMode = !englishMode;
                    symbolMode = false;
                    buildKeyboard();
                });

        addToolbarButton(toolbar, "😊", () ->
                commitText("😊"));

        addToolbarButton(toolbar, "⌫", this::deleteCharacter);

        addToolbarButton(toolbar, "▼", this::requestHideSelf);

        keyboard.addView(toolbar,
                new LinearLayout.LayoutParams(
                        -1, dp(42)));
    }

    private void addToolbarButton(
            LinearLayout parent,
            String text,
            Runnable action) {

        TextView button = new TextView(this);
        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(17);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 9));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        0, -1, 1);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));

        parent.addView(button, params);

        button.setOnClickListener(v -> action.run());
    }

    private void addKeyRow(String[] keys) {

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setPadding(dp(2), dp(2), dp(2), dp(2));

        for (String key : keys) {

            TextView button = new TextView(this);

            button.setText(key);
            button.setTextColor(WHITE);
            button.setTextSize(18);
            button.setGravity(Gravity.CENTER);
            button.setTypeface(null, Typeface.BOLD);
            button.setBackground(background(DARK, 7));

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            0, -1, 1);

            params.setMargins(dp(2), dp(2), dp(2), dp(2));

            row.addView(button, params);

            button.setOnClickListener(v -> commitText(key));
        }

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(
                        -1, 0, 1);

        keyboard.addView(row, rowParams);
    }

    private void addBottomRow() {

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setPadding(dp(3), dp(3), dp(3), dp(3));

        addBottomButton(row, "?123", () -> {
            symbolMode = !symbolMode;
            buildKeyboard();
        }, 1);

        addBottomButton(row, "🌐", () -> {
            englishMode = !englishMode;
            symbolMode = false;
            buildKeyboard();
        }, 1);

        addBottomButton(row, ",", () ->
                commitText(","), 1);

        addBottomButton(row, "SPACE", () ->
                commitText(" "), 4);

        addBottomButton(row, ".", () ->
                commitText("."), 1);

        addBottomButton(row, "↵", this::enterKey, 1);

        keyboard.addView(row,
                new LinearLayout.LayoutParams(
                        -1, dp(48)));
    }

    private void addBottomButton(
            LinearLayout parent,
            String text,
            Runnable action,
            int weight) {

        TextView button = new TextView(this);

        button.setText(text);
        button.setTextColor(
                text.equals("SPACE") ? GREEN : WHITE);
        button.setTextSize(14);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 8));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        0, -1, weight);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));

        parent.addView(button, params);

        button.setOnClickListener(v -> action.run());
    }

    private void commitText(String text) {
        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {
            connection.commitText(text, 1);
        }
    }

    private void deleteCharacter() {
        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {
            connection.deleteSurroundingText(1, 0);
        }
    }

    private void enterKey() {
        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {
            connection.commitText("\n", 1);
        }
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
