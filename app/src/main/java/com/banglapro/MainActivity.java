package com.banglapro.keyboard;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {

    private final int BLACK = Color.rgb(10, 10, 10);
    private final int DARK = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(0, 255, 120);
    private final int WHITE = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createHomeScreen();
    }

    private void createHomeScreen() {

        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackgroundColor(BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(22, 30, 22, 25);

        scrollView.addView(root);

        TextView logo = new TextView(this);
        logo.setText("বাংলা");
        logo.setTextColor(GREEN);
        logo.setTextSize(42);
        logo.setTypeface(null, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);

        root.addView(logo);

        TextView title = new TextView(this);
        title.setText("BANGLA PRO KEYBOARD");
        title.setTextColor(WHITE);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 5, 0, 10);

        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Smart • Fast • Stylish Bangla Typing");
        subtitle.setTextColor(GREEN);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 0, 0, 30);

        root.addView(subtitle);

        addButton(root, "ENABLE KEYBOARD", v -> {
            Intent intent = new Intent(
                    Settings.ACTION_INPUT_METHOD_SETTINGS
            );
            startActivity(intent);
        });

        addButton(root, "SELECT KEYBOARD", v -> {
            InputMethodManager manager =
                    (InputMethodManager) getSystemService(
                            Context.INPUT_METHOD_SERVICE
                    );

            if (manager != null) {
                manager.showInputMethodPicker();
            }
        });

        addButton(root, "KEYBOARD SETTINGS", v -> {
            try {
                Intent intent = new Intent(
                        MainActivity.this,
                        KeyboardSettingsActivity.class
                );
                startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        TextView developerTitle = new TextView(this);
        developerTitle.setText("DEVELOPER INFORMATION");
        developerTitle.setTextColor(GREEN);
        developerTitle.setTextSize(19);
        developerTitle.setTypeface(null, Typeface.BOLD);
        developerTitle.setGravity(Gravity.CENTER);
        developerTitle.setPadding(0, 35, 0, 15);

        root.addView(developerTitle);

        addInfo(root, "Developer: HM TIPU SULTAN");
        addInfo(root, "Facebook: @tipusultan8375");
        addInfo(root, "TikTok: @tipusultan8375");
        addInfo(root, "SHIBCHER-MADARIPUR");
        addInfo(root, "DHAKA, BANGLADESH");

        TextView copyright = new TextView(this);
        copyright.setText("© 2026 Bangla Pro Keyboard");
        copyright.setTextColor(GREEN);
        copyright.setTextSize(13);
        copyright.setGravity(Gravity.CENTER);
        copyright.setPadding(0, 25, 0, 10);

        root.addView(copyright);

        setContentView(scrollView);
    }

    private void addButton(
            LinearLayout parent,
            String text,
            View.OnClickListener listener
    ) {

        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.BLACK);
        button.setTextSize(15);
        button.setTypeface(null, Typeface.BOLD);

        button.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(GREEN)
        );

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        58
                );

        params.setMargins(0, 8, 0, 8);

        parent.addView(button, params);

        button.setOnClickListener(listener);
    }

    private void addInfo(LinearLayout parent, String text) {

        TextView info = new TextView(this);
        info.setText(text);
        info.setTextColor(WHITE);
        info.setTextSize(15);
        info.setGravity(Gravity.CENTER);
        info.setPadding(5, 8, 5, 8);
        info.setBackgroundColor(DARK);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 4, 0, 4);

        parent.addView(info, params);
    }
}
