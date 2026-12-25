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

    private TextView createText(
        String value,
        int size,
        int color
    ) {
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

        // LOGO TITLE

        TextView logo = createText(
            "বাংলা PRO",
            38,
            GREEN
        );

        mainLayout.addView(logo);

        TextView subtitle = createText(
            "SMART BANGLA KEYBOARD",
            13,
            WHITE
        );

        subtitle.setPadding(0, 8, 0, 25);
        mainLayout.addView(subtitle);

        // WELCOME

        TextView welcome = createText(
            "Welcome to Bangla Pro",
            22,
            WHITE
        );

        welcome.setPadding(0, 15, 0, 20);
        mainLayout.addView(welcome);

        // ENABLE KEYBOARD

        addCard(
            "⌨",
            "Enable Keyboard",
            "Activate Bangla Pro on your phone",
            this::enableKeyboard
        );

        // SELECT KEYBOARD

        addCard(
            "✓",
            "Select Keyboard",
            "Choose Bangla Pro as your keyboard",
            this::selectKeyboard
        );

        // SETTINGS

        addCard(
            "⚙",
            "Keyboard Settings",
            "Customize your keyboard",
            this::openSettings
        );

        // KEYBOARD PREVIEW

        TextView preview = createText(
            "বাংলা লিখুন সহজে ❤️",
            25,
            GREEN
        );

        preview.setPadding(0, 30, 0, 30);
        mainLayout.addView(preview);

        // DEVELOPER SECTION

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
        card.setBackground(rounded(CARD,
