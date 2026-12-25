package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Context;
import android.content.Intent;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("বাংলা Pro Keyboard");
        title.setTextSize(28);
        title.setPadding(0, 20, 0, 40);
        layout.addView(title);

        Button enableButton = new Button(this);
        enableButton.setText("Enable Keyboard");
        layout.addView(enableButton);

        enableButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                android.provider.Settings.ACTION_INPUT_METHOD_SETTINGS
            );
            startActivity(intent);
        });

        Button selectButton = new Button(this);
        selectButton.setText("Select Keyboard");
        layout.addView(selectButton);

        selectButton.setOnClickListener(v -> {
            InputMethodManager imm =
                (InputMethodManager) getSystemService(
                    Context.INPUT_METHOD_SERVICE
                );

            imm.showInputMethodPicker();
        });

        setContentView(layout);
    }
}
