package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;
import android.widget.SeekBar;

public class BanglaKeyboardService extends InputMethodService {

    private LinearLayout keyboard;
    private int page = 0;
    private int keyHeight = 52;
    private int fontSize = 21;
    private int spacing = 3;
    private boolean darkMode = false;

    private final String[][] banglaRows = {
        {"ক", "খ", "গ", "ঘ", "ঙ", "চ", "ছ", "জ", "ঝ", "ঞ"},
        {"ট", "ঠ", "ড", "ঢ", "ণ", "ত", "থ", "দ", "ধ", "ন"},
        {"প", "ফ", "ব", "ভ", "ম", "য", "র", "ল", "শ", "ষ"},
        {"স", "হ", "ড়", "ঢ়", "য়", "ং", "ঃ", "ঁ"}
    };

    private final String[][] englishRows = {
        {"q", "w", "e", "r", "t", "y", "u", "i", "o", "p"},
        {"a", "s", "d", "f", "g", "h", "j", "k", "l"},
        {"z", "x", "c", "v", "b", "n", "m"}
    };

    private final String[][] numberRows = {
        {"১", "২", "৩", "৪", "৫", "৬", "৭", "৮", "৯", "০"},
        {"@", "#", "৳", "&", "-", "+", "(", ")", "/"},
        {"*", "\"", "'", ":", ";", "!", "?", "%"}
    };

    @Override
    public View onCreateInputView() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setPadding(3, 5, 3, 5);

        showKeyboard();
        return keyboard;
    }

    private void showKeyboard() {
        if (keyboard == null) return;

        keyboard.removeAllViews();

        keyboard.setBackgroundColor(
            darkMode ? Color.rgb(35, 35, 35) : Color.rgb(230, 230, 230)
        );

        if (page == 0) {
            addRows(banglaRows);
        } else if (page == 1) {
            addRows(englishRows);
        } else if (page == 2) {
            addRows(numberRows);
        } else if (page == 3) {
            addEmoji();
        }

        addBottomRow();
    }

    private void addRows(String[][] rows) {
        for (String[] row : rows) {
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);
            line.setGravity(Gravity.CENTER);

            for (String value : row) {
                addKey(line, value, false);
            }

            keyboard.addView(line);
        }
    }

    private void addKey(LinearLayout line, String value, boolean special) {
        TextView key = new TextView(this);

        key.setText(value);
        key.setTextSize(fontSize);
        key.setGravity(Gravity.CENTER);
        key.setTypeface(Typeface.DEFAULT);

        key.setTextColor(darkMode ? Color.WHITE : Color.BLACK);

        GradientDrawable background = new GradientDrawable();
        background.setColor(
            darkMode ? Color.rgb(65, 65, 65) : Color.WHITE
        );
        background.setCornerRadius(8);

        key.setBackground(background);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                0,
                keyHeight,
                special ? 1.5f : 1f
            );

        params.setMargins(spacing, spacing, spacing, spacing);
        line.addView(key, params);

        key.setOnClickListener(v -> pressKey(value));
    }

    private void pressKey(String value) {
        InputConnection ic = getCurrentInputConnection();

        if (ic == null) return;

        switch (value) {
            case "⌫":
                ic.deleteSurroundingText(1, 0);
                break;

            case "↵":
                ic.commitText("\n", 1);
                break;

            case "Space":
                ic.commitText(" ", 1);
                break;

            default:
                ic.commitText(value, 1);
                break;
        }
    }

    private void addBottomRow() {
        LinearLayout line = new LinearLayout(this);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER);

        addKey(line, "বাংলা", true);
        addKey(line, "EN", true);
        addKey(line, "123", true);
        addKey(line, "😊", true);
        addKey(line, "Space", true);
        addKey(line, "⌫", true);
        addKey(line, "↵", true);

        keyboard.addView(line);

        LinearLayout tools = new LinearLayout(this);
        tools.setGravity(Gravity.CENTER);

        addTool(tools, "📋", this::pasteText);
        addTool(tools, "⚙", this::openSettings);
        addTool(tools, "🌙", () -> {
            darkMode = !darkMode;
            showKeyboard();
        });

        keyboard.addView(tools);
    }

    private void addTool(
        LinearLayout line,
        String text,
        Runnable action
    ) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextSize(18);

        line.addView(button);

        button.setOnClickListener(v -> action.run());
    }

    private void addEmoji() {
        String[] emojis = {
            "😀", "😂", "🥰", "😍", "😊",
            "😘", "😎", "😭", "😡", "👍",
            "❤️", "💔", "🔥", "🎉", "🙏",
            "👏", "🌹", "💯", "🤣", "😇"
        };

        LinearLayout line = new LinearLayout(this);
        line.setGravity(Gravity.CENTER);

        for (String emoji : emojis) {
            addKey(line, emoji, false);

            if (line.getChildCount() == 5) {
                keyboard.addView(line);
                line = new LinearLayout(this);
                line.setGravity(Gravity.CENTER);
            }
        }

        if (line.getChildCount() > 0) {
            keyboard.addView(line);
        }
    }

    private void pasteText() {
        ClipboardManager clipboard =
            (ClipboardManager) getSystemService(
                Context.CLIPBOARD_SERVICE
            );

        if (clipboard != null && clipboard.hasPrimaryClip()) {
            ClipData data = clipboard.getPrimaryClip();

            if (data != null && data.getItemCount() > 0) {
                CharSequence text =
                    data.getItemAt(0).coerceToText(this);

                InputConnection ic = getCurrentInputConnection();

                if (ic != null && text != null) {
                    ic.commitText(text, 1);
                }
            }
        }
    }

    private void openSettings() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 20, 30, 20);

        TextView title = new TextView(this);
        title.setText("Keyboard Settings");
        title.setTextSize(20);
        layout.addView(title);

        TextView heightLabel = new TextView(this);
        heightLabel.setText("Keyboard Height");
        layout.addView(heightLabel);

        SeekBar heightBar = new SeekBar(this);
        heightBar.setMax(80);
        heightBar.setProgress(keyHeight - 40);
        layout.addView(heightBar);

        heightBar.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(
                    SeekBar bar, int progress, boolean user
                ) {
                    keyHeight = 40 + progress;
                }

                public void onStartTrackingTouch(SeekBar bar) {}
                public void onStopTrackingTouch(SeekBar bar) {}
            }
        );

        TextView fontLabel = new TextView(this);
        fontLabel.setText("Font Size");
        layout.addView(fontLabel);

        SeekBar fontBar = new SeekBar(this);
        fontBar.setMax(20);
        fontBar.setProgress(fontSize - 12);
        layout.addView(fontBar);

        fontBar.setOnSeekBarChangeListener(
            new SeekBar.OnSeekBarChangeListener() {
                public void onProgressChanged(
                    SeekBar bar, int progress, boolean user
                ) {
                    fontSize = 12 + progress;
                }

                public void onStartTrackingTouch(SeekBar bar) {}
                public void onStopTrackingTouch(SeekBar bar) {}
            }
        );

        new AlertDialog.Builder(this)
            .setTitle("Bangla Pro Settings")
            .setView(layout)
            .setPositiveButton("Save", (dialog, which) -> showKeyboard())
            .setNegativeButton("Cancel", null)
            .show();
    }

    @Override
    public void onStartInputView(
        android.view.inputmethod.EditorInfo info,
        boolean restarting
    ) {
        super.onStartInputView(info, restarting);
        showKeyboard();
    }
}
