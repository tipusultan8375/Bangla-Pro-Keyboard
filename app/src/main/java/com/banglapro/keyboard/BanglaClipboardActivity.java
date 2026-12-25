package com.banglapro.keyboard;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class BanglaClipboardActivity extends Activity {

    private final int BACKGROUND = Color.rgb(10, 10, 10);
    private final int CARD = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(0, 255, 120);
    private final int WHITE = Color.WHITE;

    private LinearLayout historyContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 20, 16, 16);
        root.setBackgroundColor(BACKGROUND);

        TextView title = new TextView(this);
        title.setText("📋 Clipboard History");
        title.setTextColor(GREEN);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 10, 0, 20);
        root.addView(title);

        Button saveButton = new Button(this);
        saveButton.setText("📥 Save Current Clipboard");
        saveButton.setTextColor(Color.BLACK);
        saveButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(GREEN)
        );
        root.addView(saveButton);

        Button clearButton = new Button(this);
        clearButton.setText("Clear All History");
        clearButton.setTextColor(WHITE);
        clearButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        Color.rgb(170, 35, 35)
                )
        );
        root.addView(clearButton);

        ScrollView scrollView = new ScrollView(this);

        historyContainer = new LinearLayout(this);
        historyContainer.setOrientation(LinearLayout.VERTICAL);
        historyContainer.setPadding(0, 15, 0, 10);

        scrollView.addView(historyContainer);

        root.addView(
                scrollView,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0,
                        1
                )
        );

        Button closeButton = new Button(this);
        closeButton.setText("CLOSE");
        closeButton.setTextColor(Color.BLACK);
        closeButton.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(GREEN)
        );
        root.addView(closeButton);

        setContentView(root);

        saveButton.setOnClickListener(v -> saveCurrentClipboard());

        clearButton.setOnClickListener(v -> {
            BanglaClipboardManager.clear(this);
            loadHistory();

            Toast.makeText(
                    this,
                    "Clipboard history cleared",
                    Toast.LENGTH_SHORT
            ).show();
        });

        closeButton.setOnClickListener(v -> finish());

        loadHistory();
    }

    private void saveCurrentClipboard() {

        try {
            ClipboardManager clipboard =
                    (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);

            if (clipboard == null || !clipboard.hasPrimaryClip()) {
                Toast.makeText(
                        this,
                        "Clipboard is empty",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            ClipData clip = clipboard.getPrimaryClip();

            if (clip == null || clip.getItemCount() == 0) {
                Toast.makeText(
                        this,
                        "Clipboard is empty",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            CharSequence copiedText =
                    clip.getItemAt(0).coerceToText(this);

            if (copiedText == null || copiedText.toString().trim().isEmpty()) {
                Toast.makeText(
                        this,
                        "No text found in clipboard",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            BanglaClipboardManager.add(
                    this,
                    copiedText.toString()
            );

            loadHistory();

            Toast.makeText(
                    this,
                    "Text saved to clipboard history",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {
            Toast.makeText(
                    this,
                    "Could not read clipboard",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void loadHistory() {

        historyContainer.removeAllViews();

        List<String> history =
                BanglaClipboardManager.getHistory(this);

        if (history.isEmpty()) {

            TextView empty = new TextView(this);
            empty.setText("No clipboard history yet.");
            empty.setTextColor(WHITE);
            empty.setTextSize(16);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(10, 40, 10, 40);

            historyContainer.addView(empty);
            return;
        }

        for (String item : history) {

            TextView textView = new TextView(this);
            textView.setText(item);
            textView.setTextColor(WHITE);
            textView.setTextSize(16);
            textView.setPadding(16, 18, 16, 18);
            textView.setBackgroundColor(CARD);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 0, 10);

            historyContainer.addView(textView, params);

            textView.setOnClickListener(v -> {

                Intent intent = new Intent(
                        getPackageName() + ".CLIPBOARD_SELECTED"
                );

                intent.setPackage(getPackageName());
                intent.putExtra("clipboard_text", item);

                sendBroadcast(intent);

                Toast.makeText(
                        this,
                        "Text selected",
                        Toast.LENGTH_SHORT
                ).show();

                finish();
            });
        }
    }
}
