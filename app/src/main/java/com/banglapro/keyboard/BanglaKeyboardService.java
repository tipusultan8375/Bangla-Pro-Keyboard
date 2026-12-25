package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.Button;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;

public class BanglaKeyboardService extends InputMethodService {

    private final int BLACK = Color.rgb(10, 12, 12);
    private final int DARK = Color.rgb(42, 46, 46);
    private final int NEON = Color.rgb(57, 255, 20);

    private boolean english = false;
    private boolean numbers = false;

    private LinearLayout keyboard;

    @Override
    public View onCreateInputView() {
        createKeyboard();
        return keyboard;
    }

    private void createKeyboard() {

        SharedPreferences prefs =
            getSharedPreferences("keyboard_prefs", MODE_PRIVATE);

        int percent = prefs.getInt("height_percent", 133);

        int screenWidth =
            getResources().getDisplayMetrics().widthPixels;

        int baseHeight = (int)(screenWidth / 4.7f);

        int totalHeight =
            (int)(baseHeight * 1.65f * percent / 100f);

        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setBackgroundColor(BLACK);
        keyboard.setPadding(dp(4), dp(5), dp(4), dp(5));

        addToolbar();

        String[][] rows;

        if (numbers) {
            rows = new String[][] {
                {"1","2","3","4","5","6","7","8","9","0"},
                {"@","#","$","%","&","-","+","(",")","/"},
                {"=","*","\"","'",":",";","!","?","৳","."}
            };
        } else if (english) {
            rows = new String[][] {
                {"q","w","e","r","t","y","u","i","o","p"},
                {"a","s","d","f","g","h","j","k","l"},
                {"⇧","z","x","c","v","b","n","m","⌫"}
            };
        } else {
            rows = new String[][] {
                {"ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ঞ"},
                {"ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন"},
                {"প","ফ","ব","ভ","ম","য","র","ল","স","হ"}
            };
        }

        int rowHeight = Math.max(
            dp(44),
            (totalHeight - dp(65)) / 4
        );

        for (String[] row : rows) {
            LinearLayout line = new LinearLayout(this);
            line.setGravity(Gravity.CENTER);

            for (String key : row) {
                addKey(line, key, () -> handleKey(key), false);
            }

            keyboard.addView(
                line,
                new LinearLayout.LayoutParams(
                    -1,
                    rowHeight
                )
            );
        }

        addBottomRow();
    }

    private void addToolbar() {

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setGravity(Gravity.CENTER);

        addKey(toolbar, "☷", () -> {
            numbers = !numbers;
            createKeyboard();
        }, true);

        addKey(toolbar, "🌐", () -> {
            english = !english;
            numbers = false;
            createKeyboard();
        }, true);

        addKey(toolbar, "😊", () -> commit("😊"), true);

        addKey(toolbar, "⌫", this::backspace, true);

        addKey(toolbar, "✓", () -> requestHideSelf(0), true);

        keyboard.addView(
            toolbar,
            new LinearLayout.LayoutParams(-1, dp(42))
        );
    }

    private void addBottomRow() {

        LinearLayout bottom = new LinearLayout(this);
        bottom.setGravity(Gravity.CENTER);

        addKey(bottom, "?123", () -> {
            numbers = !numbers;
            createKeyboard();
        }, true);

        addKey(bottom, ",", () -> commit(","), false);

        addKey(bottom, "বাংলা/EN", () -> {
            english = !english;
            numbers = false;
            createKeyboard();
        }, true);

        addKey(bottom, "Space", () -> commit(" "), false);

        addKey(bottom, ".", () -> commit("."), false);

        addKey(bottom, "↵", this::sendEnter, true);

        keyboard.addView(
            bottom,
            new LinearLayout.LayoutParams(-1, dp(48))
        );
    }

    private void addKey(
        LinearLayout row,
        String label,
        Runnable action,
        boolean accent
    ) {

        Button button = new Button(this);

        button.setText(label);
        button.setAllCaps(false);

        button.setTextSize(
            TypedValue.COMPLEX_UNIT_SP,
            16
        );

        button.setTextColor(
            accent ? Color.BLACK : Color.WHITE
        );

        button.setBackgroundTintList(
            ColorStateList.valueOf(
                accent ? NEON : DARK
            )
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                0,
                -1,
                1
            );

        params.setMargins(
            dp(2), dp(2), dp(2), dp(2)
        );

        row.addView(button, params);

        button.setOnClickListener(v -> action.run());
    }

    private void handleKey(String key) {

        if ("⌫".equals(key)) {
            backspace();
            return;
        }

        if ("⇧".equals(key)) {
            return;
        }

        commit(key);
    }

    private void commit(String text) {

        InputConnection connection =
            getCurrentInputConnection();

        if (connection != null) {
            connection.commitText(text, 1);
        }
    }

    private void backspace() {

        InputConnection connection =
            getCurrentInputConnection();

        if (connection != null) {
            connection.deleteSurroundingText(1, 0);
        }
    }

    private void sendEnter() {

        InputConnection connection =
            getCurrentInputConnection();

        if (connection != null) {
            connection.sendKeyEvent(
                new KeyEvent(
                    KeyEvent.ACTION_DOWN,
                    KeyEvent.KEYCODE_ENTER
                )
            );
        }
    }

    private int dp(int value) {

        return (int)(
            value * getResources()
                .getDisplayMetrics().density + 0.5f
        );
    }
}
