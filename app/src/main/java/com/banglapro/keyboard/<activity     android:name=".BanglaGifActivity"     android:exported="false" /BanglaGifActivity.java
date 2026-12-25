package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class BanglaGifActivity extends Activity {

    private final int BLACK = Color.rgb(10, 10, 10);
    private final int DARK = Color.rgb(35, 35, 35);
    private final int GREEN = Color.rgb(57, 255, 20);
    private final int WHITE = Color.WHITE;

    private LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        createPanel();
    }

    private void createPanel() {

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(15, 15, 15, 15);
        root.setBackgroundColor(BLACK);

        TextView title = new TextView(this);
        title.setText("💚 Bangla Pro GIF & Stickers");
        title.setTextColor(GREEN);
        title.setTextSize(22);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 20, 10, 20);

        root.addView(title);

        Button gifButton = createButton("🎬 GIF");
        Button stickerButton = createButton("🌟 STICKERS");

        root.addView(gifButton);
        root.addView(stickerButton);

        TextView message = new TextView(this);
        message.setText(
                "GIF এবং Sticker ব্যবহার করতে\n" +
                "নিচের ক্যাটাগরি নির্বাচন করুন।\n\n" +
                "GIF Search ও Online GIF Support\n" +
                "পরবর্তী আপডেটে যুক্ত করা হবে।"
        );

        message.setTextColor(WHITE);
        message.setTextSize(16);
        message.setGravity(Gravity.CENTER);
        message.setPadding(15, 35, 15, 35);

        root.addView(
                message,
                new LinearLayout.LayoutParams(
                        -1, 0, 1
                )
        );

        Button close = createButton("CLOSE");
        close.setOnClickListener(v -> finish());

        root.addView(close);

        gifButton.setOnClickListener(v -> {
            message.setText(
                    "🎬 GIF Panel\n\n" +
                    "Online GIF Search এখনো যুক্ত হয়নি।"
            );
        });

        stickerButton.setOnClickListener(v -> {
            message.setText(
                    "🌟 Sticker Panel\n\n" +
                    "Sticker Collection পরবর্তী আপডেটে যুক্ত হবে।"
            );
        });

        setContentView(root);
    }

    private Button createButton(String text) {

        Button button = new Button(this);

        button.setText(text);
        button.setTextColor(GREEN);
        button.setTextSize(16);
        button.setTypeface(null, Typeface.BOLD);
        button.setAllCaps(false);

        GradientDrawable background =
                new GradientDrawable();

        background.setColor(DARK);
        background.setCornerRadius(20);

        button.setBackground(background);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, 55
                );

        params.setMargins(5, 8, 5, 8);

        button.setLayoutParams(params);

        return button;
    }
}
