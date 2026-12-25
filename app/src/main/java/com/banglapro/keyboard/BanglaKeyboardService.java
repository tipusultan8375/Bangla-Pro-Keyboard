package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout keyboard;
    private int page = 0;

    private final String[][] banglaRows = {
            {"অ","আ","ই","ঈ","উ","ঊ","এ","ঐ","ও","ঔ"},
            {"ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ"},
            {"ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন"},
            {"প","ফ","ব","ভ","ম","য","র","ল","শ","ষ"},
            {"স","হ","ড়","ঢ়","য়","ং","ঃ","ঁ"}
    };

    private final String[][] englishRows = {
            {"q","w","e","r","t","y","u","i","o","p"},
            {"a","s","d","f","g","h","j","k","l"},
            {"z","x","c","v","b","n","m"}
    };

    private final String[][] numberRows = {
            {"1","2","3","4","5","6","7","8","9","0"},
            {"@","#","$","%","&","-","+","(",")"},
            {"*","\"",":",";","!","?","/","."}
    };

    @Override
    public View onCreateInputView() {
        showKeyboard();
        return keyboard;
    }

    private void showKeyboard() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setPadding(4, 8, 4, 8);
        keyboard.setBackgroundColor(Color.rgb(15, 15, 15));

        String[][] rows;

        if (page == 1) {
            rows = englishRows;
        } else if (page == 2) {
            rows = numberRows;
        } else {
            rows = banglaRows;
        }

        for (String[] row : rows) {
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);
            line.setGravity(Gravity.CENTER);

            for (String key : row) {
                addKey(line, key, 1);
            }

            keyboard.addView(line, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 55));
        }

        addBottomRow();

        keyboard.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    private void addBottomRow() {
        LinearLayout line = new LinearLayout(this);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER);

        addKey(line, "বাংলা", 1);
        addKey(line, "EN", 1);
        addKey(line, "123", 1);
        addKey(line, "Space", 2);
        addKey(line, "⌫", 1);
        addKey(line, "↵", 1);

        keyboard.addView(line, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 55));
    }

    private void addKey(LinearLayout row, String text, int weight) {
        TextView key = new TextView(this);
        key.setText(text);
        key.setTextColor(Color.WHITE);
        key.setTextSize(18);
        key.setTypeface(Typeface.DEFAULT_BOLD);
        key.setGravity(Gravity.CENTER);

        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(45, 45, 45));
        bg.setCornerRadius(10);
        bg.setStroke(1, Color.rgb(80, 80, 80));
        key.setBackground(bg);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0,
                        ViewGroup.LayoutParams.MATCH_PARENT, weight);
        params.setMargins(2, 3, 2, 3);

        row.addView(key, params);

        key.setOnClickListener(v -> pressKey(text));
    }

    private void pressKey(String value) {
        InputConnection ic = getCurrentInputConnection();

        switch (value) {
            case "বাংলা":
                page = 0;
                showKeyboard();
                setInputView(keyboard);
                return;

            case "EN":
                page = 1;
                showKeyboard();
                setInputView(keyboard);
                return;

            case "123":
                page = 2;
                showKeyboard();
                setInputView(keyboard);
                return;

            case "Space":
                if (ic != null) ic.commitText(" ", 1);
                return;

            case "⌫":
                if (ic != null) {
                    ic.deleteSurroundingText(1, 0);
                }
                return;

            case "↵":
                if (ic != null) {
                    ic.commitText("\n", 1);
                }
                return;

            default:
                if (ic != null) {
                    ic.commitText(value, 1);
                }
        }
    }
}
