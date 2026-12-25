package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.content.SharedPreferences;
import android.content.Intent;
import android.content.Context;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Build;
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
import java.util.ArrayList;
import java.util.List;

public class BanglaKeyboardService extends InputMethodService {

    private final int BLACK = Color.rgb(12, 12, 12);
    private final int DARK = Color.rgb(38, 38, 38);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private LinearLayout keyboard;
    private LinearLayout suggestionRow;

    private boolean englishMode = false;
    private boolean symbolMode = false;
    private boolean extraMode = false;

    private final StringBuilder phoneticBuffer = new StringBuilder();

    private final Map<String, String> dictionary = new HashMap<>();

    private BroadcastReceiver emojiReceiver;
    private BroadcastReceiver voiceReceiver;
    private BroadcastReceiver clipboardReceiver;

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

    private final String[][] extraRows = {
            {"া", "ি", "ী", "ু", "ূ", "ৃ", "ে", "ৈ"},
            {"ো", "ৌ", "ং", "ঃ", "ঁ", "্", "়", "ৎ"},
            {"ক্ষ", "জ্ঞ", "ত্র", "শ্র", "ক্ত", "ন্দ", "ম্ব", "স্ত"}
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
        registerEmojiReceiver();
        registerVoiceReceiver();
        registerClipboardReceiver();
    }

    private void registerEmojiReceiver() {

        emojiReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                String emoji = intent.getStringExtra("selected_emoji");

                if (emoji != null && !emoji.isEmpty()) {
                    commitText(emoji);
                }
            }
        };

        registerAppReceiver(
                emojiReceiver,
                getPackageName() + ".EMOJI_SELECTED"
        );
    }

    private void registerVoiceReceiver() {

        voiceReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                String voiceText = intent.getStringExtra("voice_text");

                if (voiceText != null && !voiceText.isEmpty()) {
                    phoneticBuffer.setLength(0);
                    commitText(voiceText + " ");
                    updateSuggestions();
                }
            }
        };

        registerAppReceiver(
                voiceReceiver,
                getPackageName() + ".VOICE_RESULT"
        );
    }

    // Clipboard থেকে নির্বাচিত লেখা গ্রহণ
    private void registerClipboardReceiver() {

        clipboardReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {

                String text = intent.getStringExtra("clipboard_text");

                if (text != null && !text.isEmpty()) {
                    phoneticBuffer.setLength(0);
                    commitText(text);
                    updateSuggestions();
                }
            }
        };

        registerAppReceiver(
                clipboardReceiver,
                getPackageName() + ".CLIPBOARD_SELECTED"
        );
    }

    private void registerAppReceiver(
            BroadcastReceiver receiver,
            String action) {

        IntentFilter filter = new IntentFilter(action);

        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(
                    receiver,
                    filter,
                    Context.RECEIVER_NOT_EXPORTED
            );
        } else {
            registerReceiver(receiver, filter);
        }
    }

    @Override
    public void onDestroy() {

        if (emojiReceiver != null) {
            unregisterReceiver(emojiReceiver);
            emojiReceiver = null;
        }

        if (voiceReceiver != null) {
            unregisterReceiver(voiceReceiver);
            voiceReceiver = null;
        }

        if (clipboardReceiver != null) {
            unregisterReceiver(clipboardReceiver);
            clipboardReceiver = null;
        }

        super.onDestroy();
    }

    private void openEmojiPanel() {
        Intent intent = new Intent(this, BanglaEmojiActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    private void openVoicePanel() {
        Intent intent = new Intent(this, BanglaVoiceActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    private void openGifPanel() {
        Intent intent = new Intent(this, BanglaGifActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    // Clipboard History খুলবে
    private void openClipboardPanel() {
        Intent intent = new Intent(this, BanglaClipboardActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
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
        dictionary.put("rat", "রাত");
        dictionary.put("din", "দিন");
        dictionary.put("shokal", "সকাল");
        dictionary.put("hobe", "হবে");
        dictionary.put("korbo", "করবো");
        dictionary.put("koro", "করো");
        dictionary.put("kori", "করি");
        dictionary.put("jacchi", "যাচ্ছি");
        dictionary.put("jabo", "যাবো");
        dictionary.put("ashbo", "আসবো");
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

        int height = prefs.getInt("keyboard_height", 133);

        if (height < 100 || height > 170) {
            height = 133;
        }

        int screenHeight =
                getResources().getDisplayMetrics().heightPixels;

        int totalHeight =
                (int) (screenHeight * 0.32f * height / 100f);

        keyboard.setLayoutParams(
                new android.view.ViewGroup.LayoutParams(-1, totalHeight)
        );
    }

    private void buildKeyboard() {

        keyboard.removeAllViews();

        addToolbar();
        addSuggestionBar();

        String[][] rows;

        if (symbolMode) {
            rows = symbolRows;
        } else if (englishMode) {
            rows = englishRows;
        } else if (extraMode) {
            rows = extraRows;
        } else {
            rows = banglaRows;
        }

        for (String[] row : rows) {
            addKeyRow(row);
        }

        addBottomRow();
        updateSuggestions();
    }

    private void addToolbar() {

        LinearLayout toolbar = new LinearLayout(this);
        toolbar.setGravity(Gravity.CENTER);

        addToolbarButton(toolbar, "☷", () -> {
            symbolMode = !symbolMode;
            extraMode = false;
            buildKeyboard();
        });

        addToolbarButton(toolbar, "EN/বাং", () -> {
            englishMode = !englishMode;
            symbolMode = false;
            extraMode = false;
            phoneticBuffer.setLength(0);
            buildKeyboard();
        });

        addToolbarButton(toolbar, "কার", () -> {
            extraMode = !extraMode;
            englishMode = false;
            symbolMode = false;
            buildKeyboard();
        });

        addToolbarButton(toolbar, "😊", this::openEmojiPanel);

        addToolbarButton(toolbar, "GIF", this::openGifPanel);

        addToolbarButton(toolbar, "🎤", this::openVoicePanel);

        // Clipboard History Button
        addToolbarButton(toolbar, "📋", this::openClipboardPanel);

        addToolbarButton(toolbar, "⌫", this::deleteCharacter);

        addToolbarButton(toolbar, "▼", () -> requestHideSelf(0));

        keyboard.addView(
                toolbar,
                new LinearLayout.LayoutParams(-1, dp(42))
        );
    }

    private void addSuggestionBar() {

        suggestionRow = new LinearLayout(this);
        suggestionRow.setGravity(Gravity.CENTER);
        suggestionRow.setPadding(dp(3), dp(2), dp(3), dp(2));

        keyboard.addView(
                suggestionRow,
                new LinearLayout.LayoutParams(-1, dp(38))
        );
    }

    private void updateSuggestions() {

        if (suggestionRow == null) return;

        suggestionRow.removeAllViews();

        if (englishMode && phoneticBuffer.length() > 0) {

            String prefix =
                    phoneticBuffer.toString().toLowerCase();

            List<String> suggestions = new ArrayList<>();

            for (Map.Entry<String, String> entry :
                    dictionary.entrySet()) {

                if (entry.getKey().startsWith(prefix)
                        && !suggestions.contains(entry.getValue())) {

                    suggestions.add(entry.getValue());
                }
            }

            String corrected = BanglaAutoCorrect.correct(prefix);

            if (!corrected.equals(prefix)
                    && !suggestions.contains(corrected)) {

                suggestions.add(0, corrected);
            }

            int count = 0;

            for (String word : suggestions) {

                if (count >= 3) break;

                addSuggestion(word, () -> selectSuggestion(word));
                count++;
            }

            if (count == 0) {
                addSuggestion("লিখুন...", () -> {});
            }

            return;
        }

        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {

            CharSequence before =
                    connection.getTextBeforeCursor(100, 0);

            if (before != null) {

                List<String> predictions =
                        BanglaNextWordPrediction.predict(
                                before.toString().trim()
                        );

                int count = 0;

                for (String word : predictions) {

                    if (count >= 3) break;

                    addSuggestion(word, () -> {
                        commitText(word + " ");
                        updateSuggestions();
                    });

                    count++;
                }

                if (count > 0) return;
            }
        }

        addSuggestion("বাংলা", () -> {});
        addSuggestion("English", () -> {});
        addSuggestion("😊", this::openEmojiPanel);
    }

    private void addSuggestion(String text, Runnable action) {

        TextView item = new TextView(this);

        item.setText(text);
        item.setTextColor(GREEN);
        item.setTextSize(15);
        item.setGravity(Gravity.CENTER);
        item.setBackground(background(DARK, 7));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0, -1, 1);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));

        suggestionRow.addView(item, params);

        item.setOnClickListener(v -> action.run());
    }

    private void selectSuggestion(String banglaWord) {

        InputConnection connection = getCurrentInputConnection();

        if (connection != null && phoneticBuffer.length() > 0) {

            connection.deleteSurroundingText(
                    phoneticBuffer.length(), 0
            );

            connection.commitText(banglaWord, 1);

            phoneticBuffer.setLength(0);
            updateSuggestions();
        }
    }

    private void addToolbarButton(
            LinearLayout parent,
            String text,
            Runnable action) {

        TextView button = new TextView(this);

        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(15);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 8));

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
            button.setTextSize(17);
            button.setTypeface(null, Typeface.BOLD);
            button.setGravity(Gravity.CENTER);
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

        keyboard.addView(
                row,
                new LinearLayout.LayoutParams(-1, 0, 1)
        );
    }

    private void typePhonetic(String key) {

        phoneticBuffer.append(key);
        commitText(key);
        updateSuggestions();
    }

    private void convertPhoneticWord() {

        if (phoneticBuffer.length() == 0) return;

        String word = phoneticBuffer.toString().toLowerCase();

        String bangla = dictionary.get(word);

        if (bangla == null) {
            bangla = BanglaAutoCorrect.correct(word);
        }

        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {

            connection.deleteSurroundingText(word.length(), 0);
            connection.commitText(bangla, 1);
        }

        phoneticBuffer.setLength(0);
        updateSuggestions();
    }

    private void addBottomRow() {

        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER);
        row.setPadding(dp(3), dp(3), dp(3), dp(3));

        addBottomButton(row, "?123", () -> {
            symbolMode = !symbolMode;
            extraMode = false;
            buildKeyboard();
        }, 1);

        addBottomButton(row, "বাং", () -> {
            englishMode = false;
            symbolMode = false;
            extraMode = false;
            phoneticBuffer.setLength(0);
            buildKeyboard();
        }, 1);

        addBottomButton(row, "🌐", () -> {
            englishMode = !englishMode;
            symbolMode = false;
            extraMode = false;
            phoneticBuffer.setLength(0);
            buildKeyboard();
        }, 1);

        addBottomButton(row, "SPACE", () -> {

            if (englishMode) {
                convertPhoneticWord();
            }

            commitText(" ");

        }, 4);

        addBottomButton(row, "⌫", this::deleteCharacter, 1);

        addBottomButton(row, "↵", () -> {

            if (englishMode) {
                convertPhoneticWord();
            }

            commitText("\n");

        }, 1);

        keyboard.addView(
                row,
                new LinearLayout.LayoutParams(-1, dp(48))
        );
    }

    private void addBottomButton(
            LinearLayout parent,
            String text,
            Runnable action,
            int weight) {

        TextView button = new TextView(this);

        button.setText(text);
        button.setTextColor(
                text.equals("SPACE") ? GREEN : WHITE
        );
        button.setTextSize(13);
        button.setGravity(Gravity.CENTER);
        button.setBackground(background(DARK, 8));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(0, -1, weight);

        params.setMargins(dp(2), dp(2), dp(2), dp(2));

        parent.addView(button, params);

        button.setOnClickListener(v -> action.run());
    }

    private void deleteCharacter() {

        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {

            if (englishMode && phoneticBuffer.length() > 0) {
                phoneticBuffer.deleteCharAt(
                        phoneticBuffer.length() - 1
                );
            }

            connection.deleteSurroundingText(1, 0);
            updateSuggestions();
        }
    }

    private void commitText(String text) {

        InputConnection connection = getCurrentInputConnection();

        if (connection != null) {
            connection.commitText(text, 1);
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
