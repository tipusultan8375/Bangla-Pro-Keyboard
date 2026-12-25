package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Gravity;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class BanglaKeyboardService extends InputMethodService {

    private final int BLACK = Color.rgb(12, 12, 12);
    private final int DARK = Color.rgb(38, 38, 38);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private LinearLayout keyboard;

    private boolean englishMode = false;
    private boolean symbolMode = false;

    private int keyboardHeight = 133;

    private StringBuilder phoneticBuffer = new StringBuilder();

    private final Map<String, String> dictionary = new HashMap<>();

    private final String[][] banglaRows = {
            {"অ", "আ", "ই", "ঈ", "উ", "ঊ", "এ", "ঐ"},
            {"ক", "খ", "গ", "ঘ", "চ", "ছ", "জ", "ঝ"},
            {"ট", "ঠ", "ড", "ঢ", "ত", "থ", "দ", "ধ"}
    };

    private final String[][] englishRows = {
            {"q", "w", "e", "r", "t", "y", "u", "i", "o", "p"},
            {"a", "s", "d", "f", "g", "h", "j", "k", "l"},
            {"z", "x", "c", "v", "b", "n", "m"}
    };

    private final String[][] symbolRows = {
            {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"},
            {"@", "#", "$", "%", "&", "-", "+", "(", ")"},
            {"*", "\"", "'", ":", ";", "!", "?", "/"}
    };

    @Override
    public void onCreate() {
        super.onCreate();
        loadDictionary();
    }

    private void loadDictionary() {
        dictionary.put("ami", "আমি");
        dictionary.put("tumi", "তুমি");
        dictionary.put("apni", "আপনি");
        dictionary.put("valo", "ভালো");
        dictionary.put("bhalo", "ভালো");
        dictionary.put("bangla", "বাংলা");
        dictionary.put("bangladesh", "বাংলাদেশ");
        dictionary.put("kemon", "কেমন");
        dictionary.put("acho", "আছো");
        dictionary.put("ache", "আছে");
        dictionary.put("ki", "কি");
        dictionary.put("keno", "কেন");
        dictionary.put("kothay", "কোথায়");
        dictionary.put("amar", "আমার");
        dictionary.put("tomar", "তোমার");
        dictionary.put("naam", "নাম");
        dictionary.put("nam", "নাম");
        dictionary.put("dhonnobad", "ধন্যবাদ");
        dictionary.put("allah", "আল্লাহ");
        dictionary.put("sundor", "সুন্দর");
        dictionary.put("bhalobashi", "ভালোবাসি");
        dictionary.put("khub", "খুব");
        dictionary.put("onek", "অনেক");
        dictionary.put("taka", "টাকা");
        dictionary.put("manush", "মানুষ");
        dictionary.put("bondhu", "বন্ধু");
        dictionary.put("school", "স্কুল");
        dictionary.put("mobile", "মোবাইল");
        dictionary.put("phone", "ফোন");
        dictionary.put("pani", "পানি");
        dictionary.put("khabar", "খাবার");
        dictionary.put("raat", "রাত");
        dictionary.put("din", "দিন");
        dictionary.put("shokal", "সকাল");
        dictionary.put("rat", "রাত");
        dictionary.put("hobe", "হবে");
        dictionary.put("korbo", "করবো");
        dictionary.put("koro", "করো");
        dictionary.put("kori", "করি");
        dictionary.put("jacchi", "যাচ্ছি");
        dictionary.put("jabo", "যাবো");
        dictionary.put("ashbo", "আসবো");
        dictionary.put("amar", "আমার");
        dictionary.put("tahole", "তাহলে");
        dictionary.put("ekhon", "এখন");
        dictionary.put("ajke", "আজকে");
        dictionary.put("kal", "কাল");
        dictionary.put("na", "না");
        dictionary.put("ha", "হ্যাঁ");
        dictionary.put("hmm", "হুম");
        dictionary.put("mon", "মন");
        dictionary.put("kotha", "কথা");
        dictionary.put("likho", "লিখো");
        dictionary.put("lekha", "লেখা");
    }

    @Override
    public View onCreateInputView() {
        keyboard = new LinearLayout(this);
        keyboard.setOrientation(LinearLayout.VERTICAL);
        keyboard.setBackgroundColor(BLACK);

        refreshHeight();
        buildKeyboard();

        return keyboard;
    }

    private void refreshHeight() {
        SharedPreferences prefs =
                getSharedPreferences("BanglaProSettings", MODE_PRIVATE);

        keyboardHeight = prefs.getInt("keyboard_height", 133);

        if (keyboardHeight < 100 || keyboardHeight > 170) {
            keyboardHeight = 133;
        }

        int screenHeight =
                getResources().getDisplayMetrics().heightPixels;

        int baseHeight = (int) (screenHeight * 0.32f);

        int totalHeight =
                baseHeight * keyboardHeight / 100;

        keyboard.setLayoutParams(
                new android.view.ViewGroup.LayoutParams(
                        -1, totalHeight));
    }

    private void buildKeyboard() {
        keyboard.removeAllViews();

        addToolbar();

        String[][] rows;

        if (symbolMode) {
            rows = symbolRows;
        } else if (englishMode) {
            rows = englishRows;
        } else {
            rows = banglaRows;
        }

        for (String[] row : rows) {
            addKeyRow(row);
        }

        addBottomRow();
    }

    private void addToolbar() {
        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setGravity(Gravity.CENTER_VERTICAL);

        addToolbarButton(toolbar, "☷", () -> {
            symbolMode = !symbolMode;
            buildKeyboard();
        });

        addToolbarButton(toolbar,
                englishMode ? "বাংলা" : "EN",
                () -> {
                    englishMode = !englishMode;
                    symbolMode = false;
                    buildKeyboard();
                });

        addToolbarButton(toolbar, "😊", () ->
                commitText("😊"));

        addToolbarButton(toolbar, "⌫", this::deleteCharacter);

        addToolbarButton(toolbar, "▼", this::requestHideSelf);

        keyboard.addView(toolbar,
                new LinearLayout.LayoutParams(-1, dp(42)));
    }

    private void addToolbarButton(
            LinearLayout parent,
            String text,
            Runnable action) {

        TextView button = new TextView(this);
        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(17);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 9));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0, -1, 1);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));

        parent.addView(button, params);
        button.setOnClickListener(v -> action.run());
    }

    private void addKeyRow(String[] keys) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setPadding(dp(2), dp(2), dp(2), dp(2));

        for (String key : keys) {
            TextView button = new TextView(this);

            button.setText(key);
            button.setTextColor(WHITE);
            button.setTextSize(18);
            button.setGravity(Gravity.CENTER);
            button.setTypeface(null, Typeface.BOLD);
            button.setBackground(background(DARK, 7));

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(0, -1, 1);

            params.setMargins(dp(2), dp(2), dp(2), dp(2));

            row.addView(button, params);

            button.setOnClickListener(v -> {
                if (englishMode && !symbolMode) {
                    typePhonetic(key);
                } else {
                    commitText(key);
                }
            });
        }

        keyboard.addView(row,
                new LinearLayout.LayoutParams(-1, 0, 1));
    }

    private void typePhonetic(String key) {
        phoneticBuffer.append(key);
        commitText(key);
    }

    private void convertPhoneticWord() {
        if (phoneticBuffer.length() == 0) return;

        String word = phoneticBuffer.toString().toLowerCase();

        String bangla = dictionary.get(word);

        if (bangla != null) {
            InputConnection connection = getCurrentInputConnection();

            if (connection != null) {
                connection.deleteSurroundingText(word.length(), 0);
                connection.commitText(bangla, 1);
            }
        }

        phoneticBuffer.setLength(0);
    }

    private void addBottomRow() {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setPadding(dp(3), dp(3), dp(3), dp(3));

        addBottomButton(row, "?123", () -> {
            symbolMode = !symbolMode;
            buildKeyboard();
        }, 1);

        addBottomButton(row, "🌐", () -> {
            englishMode = !englishMode;
            symbolMode = false;
            phoneticBuffer.setLength(0);
            buildKeyboard();
        }, 1);

        addBottomButton(row, ",", () ->
                commitText(","), 1);

        addBottomButton(row, "SPACE", () -> {
            convertPhoneticWord();
            commitText(" ");
        }, 4);

        addBottomButton(row, ".", () ->
                commitText("."), 1);

        addBottomButton(row, "↵", () -> {
            convertPhoneticWord();
            commitText("\n");
        }, 1);

        keyboard.addView(row,
                new LinearLayout.LayoutParams(-1, dp(48)));
    }

    private void addBottomButton(
            LinearLayout parent,
            String text,
            Runnable action,
            int weight) {

        TextView button = new TextView(this);

        button.setText(text);
        button.setTextColor(
                text.equals("SPACE") ? GREEN : WHITE);
        button.setTextSize(14);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 8));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0, -1, weight);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));

        parent.addView(button, params);
        button.setOnClickListener(v -> action.run());
    }

    private void commitText(String text) {
        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {
            connection.commitText(text, 1);
        }
    }

    private void deleteCharacter() {
        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {
            if (phoneticBuffer.length() > 0) {
                phoneticBuffer.deleteCharAt(
                        phoneticBuffer.length() - 1);
            }

            connection.deleteSurroundingText(1, 0);
        }
    }

    private GradientDrawable background(int color, int radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        return drawable;
    }

    private int dp(int value) {
        return (int) (value *
                getResources().getDisplayMetrics().density);
    }
}
