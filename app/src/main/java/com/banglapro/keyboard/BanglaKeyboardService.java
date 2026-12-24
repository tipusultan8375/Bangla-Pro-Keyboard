package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

public class BanglaKeyboardService extends InputMethodService {

    @Override
    public View onCreateInputView() {

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setBackgroundColor(Color.BLACK);
        main.setPadding(5, 10, 5, 10);

        String[][] keys = {
            {"অ","আ","ই","ঈ","উ","ঊ"},
            {"ক","খ","গ","ঘ","ঙ","চ"},
            {"ছ","জ","ঝ","ট","ঠ","ড"},
            {"ত","থ","দ","ধ","ন","প"},
            {"ফ","ব","ভ","ম","য","র"},
            {"ল","শ","ষ","স","হ","ড়"}
        };

        for (String[] row : keys) {

            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);

            for (String key : row) {

                Button button = new Button(this);
                button.setText(key);
                button.setTextColor(Color.WHITE);
                button.setTextSize(22);
                button.setTypeface(Typeface.DEFAULT_BOLD);
                button.setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(
                        Color.rgb(40,40,40)
                    )
                );

                LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                        0, 100, 1
                    );

                params.setMargins(2, 3, 2, 3);

                line.addView(button, params);

                button.setOnClickListener(v -> {
                    if (getCurrentInputConnection() != null) {
                        getCurrentInputConnection()
                            .commitText(key, 1);
                    }
                });
            }

            main.addView(line);
        }

        return main;
    }
}
