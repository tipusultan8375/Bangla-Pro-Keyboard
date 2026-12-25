package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class MainActivity extends Activity {

    private LinearLayout mainLayout;

    private final int BACKGROUND = Color.rgb(10, 10, 10);
    private final int CARD = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(0, 255, 120);
    private final int WHITE = Color.WHITE;
    private final int GRAY = Color.LTGRAY;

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

    private TextView createText(String value, int size, int color) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);
        text.setGravity(Gravity.CENTER);
        text.setTypeface(Typeface.DEFAULT_BOLD);
        return text;
    }

    private void createHomePage() {

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BACKGROUND);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(22, 35, 22, 30);

        scroll.addView(mainLayout);

        TextView logo = createText(
                "বাংলা PRO", 38, GREEN
        );
        mainLayout.addView(logo);

        TextView subtitle = createText(
                "SMART BANGLA KEYBOARD", 13, WHITE
        );
        subtitle.setPadding(0, 8, 0, 25);
        mainLayout.addView(subtitle);

        TextView welcome = createText(
                "Welcome to Bangla Pro", 22, WHITE
        );
        welcome.setPadding(0, 15, 0, 20);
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

        TextView preview = createText(
                "বাংলা লিখুন সহজে ❤️", 25, GREEN
        );
        preview.setPadding(0, 30, 0, 30);
        mainLayout.addView(preview);

        addDeveloperSection();

        setContentView(scroll);
    }

    private void addCard(
            String icon,
            String title,
            String description,
            Runnable action
    ) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setBackground(rounded(CARD, 20));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, -2
                );

        params.setMargins(0, 10, 0, 10);

        TextView heading = createText(
                icon + "  " + title, 20, GREEN
        );

        TextView detail = createText(
                description, 13, WHITE
        );

        detail.setPadding(0, 12, 0, 5);

        card.addView(heading);
        card.addView(detail);

        card.setOnClickListener(v -> action.run());

        mainLayout.addView(card, params);
    }

    private void addDeveloperSection() {

        LinearLayout developerCard = new LinearLayout(this);
        developerCard.setOrientation(LinearLayout.VERTICAL);
        developerCard.setPadding(20, 22, 20, 22);
        developerCard.setBackground(rounded(CARD, 22));

        TextView heading = createText(
                "DEVELOPER INFORMATION", 19, GREEN
        );

        heading.setPadding(0, 0, 0, 20);
        developerCard.addView(heading);

        addDeveloperText(
                developerCard,
                "DEVELOPER",
                "HM TIPU SULTAN"
        );

        addDeveloperText(
                developerCard,
                "FACEBOOK",
                "@tipusultan8375"
        );

        addDeveloperText(
                developerCard,
                "TIKTOK",
                "@tipusultan8375"
        );

        addDeveloperText(
                developerCard,
                "LOCATION",
                "SHIBCHER - MADARIPUR,\nDHAKA, BANGLADESH"
        );

        TextView copyright = createText(
                "© 2026 Bangla Pro Keyboard", 12, GRAY
        );

        copyright.setPadding(0, 22, 0, 0);
        developerCard.addView(copyright);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, 20, 0, 10);

        mainLayout.addView(developerCard, params);
    }

    private void addDeveloperText(
            LinearLayout parent,
            String label,
            String value
    ) {

        TextView text = new TextView(this);

        text.setText(label + "\n" + value);
        text.setTextColor(WHITE);
        text.setTextSize(15);
        text.setGravity(Gravity.CENTER);
        text.setTypeface(Typeface.DEFAULT_BOLD);
        text.setPadding(0, 10, 0, 12);

        parent.addView(text);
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
                "About Bangla Pro"
        };

        new android.app.AlertDialog.Builder(this)
                .setTitle("Bangla Pro Settings")
                .setItems(options, (dialog, which) -> {

                    if (which == 0) {
                        enableKeyboard();
                    } else if (which == 1) {
                        selectKeyboard();
                    } else {
                        new android.app.AlertDialog.Builder(this)
                                .setTitle("About Bangla Pro")
                                .setMessage(
                                        "Bangla Pro Keyboard\n" +
                                        "Developer: HM TIPU SULTAN\n" +
                                        "Version: 1.0"
                                )
                                .setPositiveButton("OK", null)
                                .show();
                    }

                })
                .setNegativeButton("Close", null)
                .show();
    }

}
