package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.inputmethod.InputConnection;

public class BanglaKeyboardService extends InputMethodService {

    private int language = 0;

    private final String[][] layouts = {
        {"ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ট",
         "ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন","প",
         "ফ","ব","ভ","ম","য","র","ল","শ","ষ","স",
         "হ","ড়","য়","ং","ঃ","অ","আ","ই","ঈ","উ"},

        {"q","w","e","r","t","y","u","i","o","p",
         "a","s","d","f","g","h","j","k","l",
         "z","x","c","v","b","n","m"},

        {"q","w","e","r","t","y","u","i","o","p",
         "a","s","d","f","g","h","j","k","l",
         "z","x","c","v","b","n","m"}
    };

    private String[] getKeys() {
        return layouts[language];
    }

    @Override
    public View onCreateInputView() {
        return createKeyboard();
    }

    private View createKeyboard() {
        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(4, 8, 4, 8);
        main.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("Bangla Pro   " +
                (language == 0 ? "বাংলা" :
                language == 1 ? "English" : "Italiano"));
        title.setTextColor(Color.WHITE);
        title.setTextSize(17);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        String[] keys = getKeys();

        int columns = 10;
        int index = 0;

        for (int row = 0; row < 4; row++) {
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);

            for (int col = 0; col < columns && index < keys.length; col++) {
                String key = keys[index++];
                addKey(line, key, 0);
            }

            main.addView(line);
        }

        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.HORIZONTAL);

        addKey(controls, "🌐", 1);
        addKey(controls, "⌫", 2);
        addKey(controls, "Space", 3);
        addKey(controls, "Enter", 4);

        main.addView(controls);

        return main;
    }

    private void addKey(LinearLayout line, String text, int action) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.WHITE);
        button.setTextSize(16);
        button.setTypeface(Typeface.DEFAULT_BOLD);

        int bg = action == 4 ?
                Color.rgb(230, 180, 0) :
                Color.rgb(45, 45, 45);

        button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(bg));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0, 55, 1);

        params.setMargins(2, 3, 2, 3);
        line.addView(button, params);

        button.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (action == 1) {
                language = (language + 1) % 3;
                setInputView(createKeyboard());
            } else if (ic != null && action == 2) {
                ic.deleteSurroundingText(1, 0);
            } else if (ic != null && action == 3) {
                ic.commitText(" ", 1);
            } else if (ic != null && action == 4) {
                ic.commitText("\n", 1);
            } else if (ic != null) {
                ic.commitText(text, 1);
            }
        });
    }
}
