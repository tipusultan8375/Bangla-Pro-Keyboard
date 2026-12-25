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
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class BanglaGifActivity extends Activity {

    private final int BLACK = Color.rgb(10, 10, 10);
    private final int DARK = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private LinearLayout root;
    private LinearLayout content;

    private final String[] stickers = {
            "😀", "😂", "🥰", "😍",
            "😎", "😭", "😡", "🤔",
            "❤️", "🔥", "👍", "👏",
            "🙏", "🎉", "💯", "😘",
            "🥳", "🤩", "😇", "🤣",
            "🐱", "🐶", "🌹", "🌸",
            "⭐", "✨", "💖", "💚",
            "🤝", "💪", "☕", "🎂"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        createScreen();
        showStickers();
    }

    private void createScreen() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(12, 12, 12, 12);
        root.setBackgroundColor(BLACK);

        TextView title = new TextView(this);
        title.setText("Bangla Pro GIF & Stickers");
        title.setTextColor(GREEN);
        title.setTextSize(21);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(5, 15, 5, 20);

        root.addView(title);

        LinearLayout tabs = new LinearLayout(this);
        tabs.setOrientation(LinearLayout.HORIZONTAL);

        Button gifButton = createButton("GIF");
        Button stickerButton = createButton("STICKERS");
        Button closeButton = createButton("CLOSE");

        tabs.addView(gifButton,
                new LinearLayout.LayoutParams(0, 48, 1));

        tabs.addView(stickerButton,
                new LinearLayout.LayoutParams(0, 48, 1));

        tabs.addView(closeButton,
                new LinearLayout.LayoutParams(0, 48, 1));

        root.addView(tabs);

        ScrollView scrollView = new ScrollView(this);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(5, 15, 5, 15);

        scrollView.addView(content);

        root.addView(scrollView,
                new LinearLayout.LayoutParams(
                        -1, 0, 1
                ));

        gifButton.setOnClickListener(v -> showGifPanel());

        stickerButton.setOnClickListener(v -> showStickers());

        closeButton.setOnClickListener(v -> finish());

        setContentView(root);
    }

    private Button createButton(String text) {

        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(12);
        button.setAllCaps(false);
        button.setBackground(createBackground(DARK, GREEN));

        return button;
    }

    private GradientDrawable createBackground(
            int backgroundColor, int strokeColor) {

        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(backgroundColor);
        drawable.setCornerRadius(15);
        drawable.setStroke(2, strokeColor);

        return drawable;
    }

    private void showStickers() {

        content.removeAllViews();

        TextView heading = new TextView(this);
        heading.setText("Choose Your Sticker");
        heading.setTextColor(GREEN);
        heading.setTextSize(18);
        heading.setPadding(5, 5, 5, 15);

        content.addView(heading);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);

        for (String sticker : stickers) {

            TextView item = new TextView(this);

            item.setText(sticker);
            item.setTextSize(32);
            item.setGravity(Gravity.CENTER);
            item.setBackground(
                    createBackground(DARK, GREEN)
            );

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();

            params.width = 0;
            params.height = 75;
            params.columnSpec =
                    GridLayout.spec(GridLayout.UNDEFINED, 1f);

            params.setMargins(4, 4, 4, 4);

            grid.addView(item, params);

            item.setOnClickListener(v ->
                    sendSticker(sticker)
            );
        }

        content.addView(grid);
    }

    private void showGifPanel() {

        content.removeAllViews();

        TextView heading = new TextView(this);
        heading.setText("GIF Search");
        heading.setTextColor(GREEN);
        heading.setTextSize(20);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(5, 25, 5, 15);

        content.addView(heading);

        TextView message = new TextView(this);
        message.setText(
                "Online GIF search is coming soon!\n\n" +
                "GIF service connect করতে Tenor বা GIPHY API প্রয়োজন।"
        );

        message.setTextColor(WHITE);
        message.setTextSize(16);
        message.setGravity(Gravity.CENTER);
        message.setPadding(15, 25, 15, 25);

        content.addView(message);
    }

    private void sendSticker(String sticker) {

        try {

            Intent intent = new Intent(
                    getPackageName() + ".EMOJI_SELECTED"
            );

            intent.setPackage(getPackageName());

            intent.putExtra("selected_emoji", sticker);

            sendBroadcast(intent);

            Toast.makeText(
                    this,
                    "Sticker selected",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Sticker পাঠানো যায়নি",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
