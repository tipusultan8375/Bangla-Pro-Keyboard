package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

LinearLayout mainLayout;

int background = Color.rgb(15, 25, 45);
int cardColor = Color.rgb(29, 43, 68);
int white = Color.WHITE;
int green = Color.rgb(0, 210, 145);

@Override
protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    createHomePage();
}

private GradientDrawable rounded(int color, int radius) {
    GradientDrawable drawable = new GradientDrawable();
    drawable.setColor(color);
    drawable.setCornerRadius(radius);
    return drawable;
}

private TextView text(String value, int size, int color) {
    TextView tv = new TextView(this);
    tv.setText(value);
    tv.setTextSize(size);
    tv.setTextColor(color);
    tv.setGravity(Gravity.CENTER);
    tv.setTypeface(Typeface.DEFAULT_BOLD);
    return tv;
}

private void createHomePage() {

    mainLayout = new LinearLayout(this);
    mainLayout.setOrientation(LinearLayout.VERTICAL);
    mainLayout.setPadding(24, 35, 24, 25);
    mainLayout.setBackgroundColor(background);

    TextView logo = text("বাংলা PRO", 34, green);
    mainLayout.addView(logo);

    TextView subtitle = text(
        "SMART BANGLA KEYBOARD",
        13,
        white
    );

    LinearLayout.LayoutParams subtitleParams =
        new LinearLayout.LayoutParams(-1, 60);

    mainLayout.addView(subtitle, subtitleParams);

    TextView welcome = text(
        "Welcome to Bangla Pro Keyboard",
        19,
        white
    );

    welcome.setPadding(0, 25, 0, 25);
    mainLayout.addView(welcome);

    addCard(
        "⌨",
        "Enable Keyboard",
        "Activate Bangla Pro on your phone",
        this::enableKeyboard
    );

    addCard(
        "✓",
        "Select Keyboard",
        "Choose Bangla Pro as your keyboard",
        this::selectKeyboard
    );

    addCard(
        "⚙",
        "Keyboard Settings",
        "Customize your keyboard",
        this::openSettings
    );

    TextView preview = text(
        "বাংলা লিখুন সহজে ❤️",
        25,
        green
    );

    preview.setPadding(0, 35, 0, 20);
    mainLayout.addView(preview);

    TextView footer = text(
        "Bangla Pro Keyboard • Version 1.0",
        12,
        Color.LTGRAY
    );

    mainLayout.addView(footer);

    setContentView(mainLayout);
}

private void addCard(
    String icon,
    String title,
    String description,
    Runnable action
) {

    LinearLayout card = new LinearLayout(this);
    card.setOrientation(LinearLayout.VERTICAL);
    card.setPadding(18, 16, 18, 16);
    card.setBackground(rounded(cardColor, 22));

    LinearLayout.LayoutParams params =
        new LinearLayout.LayoutParams(-1, -2);

    params.setMargins(0, 10, 0, 10);

    TextView heading = text(
        icon + "  " + title,
        20,
        green
    );

    TextView detail = text(
        description,
        13,
        white
    );

    detail.setPadding(0, 12, 0, 5);

    card.addView(heading);
    card.addView(detail);

    card.setOnClickListener(v -> action.run());

    mainLayout.addView(card, params);
}

private void enableKeyboard() {

    Intent intent = new Intent(
        android.provider.Settings.ACTION_INPUT_METHOD_SETTINGS
    );

    startActivity(intent);
}

private void selectKeyboard() {

    InputMethodManager imm =
        (InputMethodManager) getSystemService(
            Context.INPUT_METHOD_SERVICE
        );

    if (imm != null) {
        imm.showInputMethodPicker();
    }
}

private void openSettings() {

    String[] options = {
        "Enable Keyboard",
        "Select Keyboard",
        "Keyboard Height",
        "About Bangla Pro"
    };

    new android.app.AlertDialog.Builder(this)
        .setTitle("Bangla Pro Settings")
        .setItems(options, (dialog, which) -> {

            if (which == 0) {
                enableKeyboard();
            } else if (which == 1) {
                selectKeyboard();
            } else if (which == 2) {
                new android.app.AlertDialog.Builder(this)
                    .setTitle("Keyboard Height")
                    .setMessage(
                        "Keyboard height customization is available inside the keyboard settings."
                    )
                    .setPositiveButton("OK", null)
                    .show();
            } else {
                new android.app.AlertDialog.Builder(this)
                    .setTitle("About Bangla Pro")
                    .setMessage(
                        "Bangla Pro Keyboard\nVersion 1.0"
                    )
                    .setPositiveButton("OK", null)
                    .show();
            }

        })
        .setNegativeButton("Close", null)
        .show();
}

}
