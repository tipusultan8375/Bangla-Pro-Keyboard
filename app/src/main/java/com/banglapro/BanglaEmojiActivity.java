package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class BanglaEmojiActivity extends Activity {

    private final int BLACK = Color.rgb(10, 10, 10);
    private final int DARK = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private LinearLayout root;
    private GridLayout emojiGrid;

    private String currentCategory = "Smileys";

    private final String[][] categories = {
            {
                    "Smileys",
                    "😀","😃","😄","😁","😆","😅","😂","🤣",
                    "😊","😇","🙂","🙃","😉","😌","😍","🥰",
                    "😘","😗","😙","😚","😋","😛","😜","🤪",
                    "😎","🤩","🥳","😭","😢","😡","🤔","🤗"
            },
            {
                    "People",
                    "👋","🤚","✋","🖐️","👌","✌️","🤞","🤟",
                    "🤘","🤙","👈","👉","👆","👇","👍","👎",
                    "👏","🙌","🙏","💪","🫶","❤️","🧑","👨"
            },
            {
                    "Animals",
                    "🐶","🐱","🐭","🐹","🐰","🦊","🐻","🐼",
                    "🐨","🐯","🦁","🐮","🐷","🐸","🐵","🐔",
                    "🐧","🐦","🦄","🐝","🦋","🐢","🐬","🦖"
            },
            {
                    "Food",
                    "🍎","🍊","🍋","🍇","🍉","🍓","🍒","🍑",
                    "🥭","🍍","🥥","🥑","🍔","🍟","🍕","🌭",
                    "🍿","🍩","🍪","🎂","🍰","🍫","☕","🍵"
            },
            {
                    "Hearts",
                    "❤️","🧡","💛","💚","💙","💜","🖤","🤍",
                    "🤎","💔","❣️","💕","💞","💓","💗","💖",
                    "💘","💝","💟","♥️","💌","💋"
            },
            {
                    "Symbols",
                    "⭐","🌟","✨","🔥","💯","✅","❌","❗",
                    "❓","💢","💤","🎵","🎶","♻️","⚡","☀️",
                    "🌈","☘️","🎉","🎊","🏆","💎"
            }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createScreen();
        showEmojis(currentCategory, "");
    }

    private void createScreen() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(10, 10, 10, 10);
        root.setBackgroundColor(BLACK);

        TextView title = new TextView(this);
        title.setText("💚 Bangla Pro Emoji");
        title.setTextColor(GREEN);
        title.setTextSize(23);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 15, 10, 15);

        root.addView(title);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Search Emoji...");
        search.setHintTextColor(Color.GRAY);
        search.setTextColor(WHITE);
        search.setTextSize(16);
        search.setPadding(15, 8, 15, 8);
        search.setBackground(roundBackground(DARK, 15));

        root.addView(search);

        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);

        LinearLayout categoryBar = new LinearLayout(this);
        categoryBar.setOrientation(LinearLayout.HORIZONTAL);

        String[] names = {
                "Smileys", "People", "Animals",
                "Food", "Hearts", "Symbols",
                "Recent", "Favorites"
        };

        for (String name : names) {

            Button button = new Button(this);
            button.setText(name);
            button.setTextColor(GREEN);
            button.setTextSize(12);
            button.setAllCaps(false);
            button.setBackground(roundBackground(DARK, 12));

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            -2, 48
                    );

            params.setMargins(4, 8, 4, 8);
            categoryBar.addView(button, params);

            button.setOnClickListener(v -> {
                currentCategory = name;
                showEmojis(name, search.getText().toString());
            });
        }

        scroll.addView(categoryBar);
        root.addView(scroll);

        emojiGrid = new GridLayout(this);
        emojiGrid.setColumnCount(6);

        root.addView(
                emojiGrid,
                new LinearLayout.LayoutParams(
                        -1, 0, 1
                )
        );

        search.addTextChangedListener(
                new android.text.TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s, int start,
                            int count, int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s, int start,
                            int before, int count) {

                        showEmojis(
                                currentCategory,
                                s.toString()
                        );
                    }

                    @Override
                    public void afterTextChanged(
                            android.text.Editable s) {
                    }
                }
        );

        Button close = new Button(this);
        close.setText("CLOSE");
        close.setTextColor(BLACK);
        close.setTextSize(15);
        close.setTypeface(null, Typeface.BOLD);
        close.setBackground(roundBackground(GREEN, 15));

        close.setOnClickListener(v -> finish());

        root.addView(close);

        setContentView(root);
    }

    private void showEmojis(String category, String query) {

        emojiGrid.removeAllViews();

        List<String> emojis = new ArrayList<>();

        if (category.equals("Recent")) {

            emojis.addAll(
                    BanglaEmojiManager.getRecent()
            );

        } else if (category.equals("Favorites")) {

            emojis.addAll(
                    BanglaEmojiManager.getFavorites()
            );

        } else {

            for (String[] group : categories) {

                if (group[0].equals(category)) {

                    for (int i = 1; i < group.length; i++) {
                        emojis.add(group[i]);
                    }
                }
            }
        }

        for (String emoji : emojis) {

            if (!query.isEmpty()
                    && !emoji.contains(query)) {
                continue;
            }

            TextView item = new TextView(this);

            item.setText(emoji);
            item.setTextSize(29);
            item.setGravity(Gravity.CENTER);
            item.setBackground(roundBackground(DARK, 12));

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();

            params.width = 0;
            params.height = 65;
            params.columnSpec =
                    GridLayout.spec(
                            GridLayout.UNDEFINED, 1f
                    );

            params.setMargins(3, 3, 3, 3);

            emojiGrid.addView(item, params);

            item.setOnClickListener(v -> {

                sendEmoji(emoji);

            });

            item.setOnLongClickListener(v -> {

                BanglaEmojiManager.addFavorite(emoji);

                android.widget.Toast.makeText(
                        this,
                        "Added to Favorites 💚",
                        android.widget.Toast.LENGTH_SHORT
                ).show();

                return true;
            });
        }
    }

    private void sendEmoji(String emoji) {

        BanglaEmojiManager.addRecent(emoji);

        Intent intent = new Intent(
                getPackageName() + ".EMOJI_SELECTED"
        );

        intent.setPackage(getPackageName());
        intent.putExtra("selected_emoji", emoji);

        sendBroadcast(intent);

        finish();
    }

    private GradientDrawable roundBackground(
            int color, int radius) {

        GradientDrawable drawable =
                new GradientDrawable();

        drawable.setColor(color);
        drawable.setCornerRadius(radius);

        return drawable;
    }
}
