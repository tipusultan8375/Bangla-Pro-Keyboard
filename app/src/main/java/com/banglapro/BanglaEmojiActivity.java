package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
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
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class BanglaEmojiActivity extends Activity {

    private final int BLACK = Color.rgb(12, 12, 12);
    private final int DARK = Color.rgb(38, 38, 38);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private BanglaEmojiManager emojiManager;

    private LinearLayout root;
    private GridLayout emojiGrid;
    private EditText searchBox;

    private List<String> currentEmojis = new ArrayList<>();

    private int dp(float value) {
        return (int) (value *
                getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        emojiManager = new BanglaEmojiManager(this);

        buildScreen();
        showCategory(0);
    }

    private void buildScreen() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(8), dp(8), dp(8), dp(8));
        root.setBackgroundColor(BLACK);

        setContentView(root);

        TextView title = new TextView(this);
        title.setText("😊  Bangla Pro Emoji");
        title.setTextColor(GREEN);
        title.setTextSize(22);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        root.addView(title,
                new LinearLayout.LayoutParams(-1, dp(50)));

        searchBox = new EditText(this);
        searchBox.setHint("Search category...");
        searchBox.setHintTextColor(Color.GRAY);
        searchBox.setTextColor(WHITE);
        searchBox.setSingleLine(true);
        searchBox.setBackground(makeBackground(DARK, 10));

        root.addView(searchBox,
                new LinearLayout.LayoutParams(-1, dp(45)));

        searchBox.addTextChangedListener(
                new android.text.TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                if (s.length() > 0) {
                    showSearch(s.toString());
                } else {
                    showCategory(0);
                }
            }

            @Override
            public void afterTextChanged(
                    android.text.Editable s) {
            }
        });

        HorizontalScrollView scroll = new HorizontalScrollView(this);

        LinearLayout categories = new LinearLayout(this);
        categories.setOrientation(LinearLayout.HORIZONTAL);

        scroll.addView(categories);

        addCategoryButton(categories, "🕘 Recent",
                () -> showSpecial(emojiManager.getRecent()));

        addCategoryButton(categories, "⭐ Favorite",
                () -> showSpecial(emojiManager.getFavorites()));

        List<BanglaEmojiManager.Category> list =
                emojiManager.getCategories();

        for (int i = 0; i < list.size(); i++) {

            final int index = i;

            BanglaEmojiManager.Category category = list.get(i);

            addCategoryButton(
                    categories,
                    category.icon + " " + category.name,
                    () -> showCategory(index));
        }

        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, dp(55)));

        emojiGrid = new GridLayout(this);
        emojiGrid.setColumnCount(8);
        emojiGrid.setPadding(dp(3), dp(5), dp(3), dp(5));

        android.widget.ScrollView gridScroll =
                new android.widget.ScrollView(this);

        gridScroll.addView(emojiGrid);

        root.addView(gridScroll,
                new LinearLayout.LayoutParams(
                        -1, 0, 1));

        Button close = new Button(this);
        close.setText("CLOSE");
        close.setTextColor(GREEN);
        close.setBackground(makeBackground(DARK, 10));

        root.addView(close,
                new LinearLayout.LayoutParams(-1, dp(45)));

        close.setOnClickListener(v -> finish());
    }

    private void addCategoryButton(
            LinearLayout parent,
            String text,
            Runnable action) {

        TextView button = new TextView(this);

        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(13);
        button.setGravity(Gravity.CENTER);
        button.setPadding(dp(10), 0, dp(10), 0);
        button.setBackground(makeBackground(DARK, 8));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-2, dp(42));

        params.setMargins(dp(3), dp(4), dp(3), dp(4));

        parent.addView(button, params);

        button.setOnClickListener(v -> action.run());
    }

    private void showCategory(int index) {

        List<BanglaEmojiManager.Category> categories =
                emojiManager.getCategories();

        if (index < 0 || index >= categories.size()) {
            return;
        }

        showSpecial(categories.get(index).emojis);
    }

    private void showSearch(String query) {
        showSpecial(emojiManager.search(query));
    }

    private void showSpecial(List<String> emojis) {

        currentEmojis.clear();
        currentEmojis.addAll(emojis);

        emojiGrid.removeAllViews();

        for (String emoji : currentEmojis) {

            TextView item = new TextView(this);

            item.setText(emoji);
            item.setTextSize(25);
            item.setGravity(Gravity.CENTER);
            item.setBackground(makeBackground(DARK, 8));

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();

            params.width = dp(42);
            params.height = dp(48);
            params.setMargins(dp(2), dp(2), dp(2), dp(2));

            emojiGrid.addView(item, params);

            item.setOnClickListener(v -> selectEmoji(emoji));

            item.setOnLongClickListener(v -> {
                emojiManager.addFavorite(emoji);
                Toast.makeText(
                        this,
                        "Added to favorites",
                        Toast.LENGTH_SHORT
                ).show();
                return true;
            });
        }
    }

    private void selectEmoji(String emoji) {

        emojiManager.addRecent(emoji);

        android.content.Intent result =
                new android.content.Intent();

        result.putExtra("selected_emoji", emoji);

        setResult(RESULT_OK, result);

        Toast.makeText(
                this,
                "Emoji selected: " + emoji,
                Toast.LENGTH_SHORT
        ).show();
    }

    private GradientDrawable makeBackground(
            int color, int radius) {

        GradientDrawable drawable = new GradientDrawable();

        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));

        return drawable;
    }
}
