package com.banglapro.keyboard;

import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

public class BanglaKeyboardService extends InputMethodService {

private int page = 0;
private LinearLayout root;
private float downX;

private final String[][][] layouts = {
    {
        {"ক","খ","গ","ঘ","ঙ","চ","ছ","জ","ঝ","ঞ"},
        {"ট","ঠ","ড","ঢ","ণ","ত","থ","দ","ধ","ন"},
        {"প","ফ","ব","ভ","ম","য","র","ল","শ","ষ"},
        {"স","হ","ড়","ঢ়","য়","ৎ","ং","ঃ","ঁ","্"}
    },
    {
        {"q","w","e","r","t","y","u","i","o","p"},
        {"a","s","d","f","g","h","j","k","l"},
        {"z","x","c","v","b","n","m"}
    },
    {
        {"অ","আ","ই","ঈ","উ","ঊ","ঋ"},
        {"া","ি","ী","ু","ূ","ৃ","ে","ৈ"},
        {"ো","ৌ","ং","ঃ","ঁ","্","ৎ"}
    }
};

private int dp(float n) {
    return (int)(n * getResources()
            .getDisplayMetrics().density);
}

@Override
public View onCreateInputView() {
    return createKeyboard();
}

private View createKeyboard() {

    root = new LinearLayout(this);
    root.setOrientation(LinearLayout.VERTICAL);
    root.setPadding(dp(4),dp(5),dp(4),dp(5));
    int screenHeight = getResources()
        .getDisplayMetrics().heightPixels;

int keyboardHeight = (int)(screenHeight * 0.33f);

root.setLayoutParams(
    new LinearLayout.LayoutParams(
        -1,
        keyboardHeight
    )
);
    root.setBackgroundColor(Color.rgb(25,26,31));

    root.setOnTouchListener((v,e) -> {
        if(e.getAction() == MotionEvent.ACTION_DOWN) {
            downX = e.getX();
        }

        if(e.getAction() == MotionEvent.ACTION_UP) {
            float dx = e.getX() - downX;

            if(Math.abs(dx) > dp(70)) {
                page = (page + (dx < 0 ? 1 : 2)) % 3;
                setInputView(createKeyboard());
                return true;
            }
        }
        return false;
    });

    TextView title = new TextView(this);
    title.setText("Bangla Pro   •   " +
            (page == 0 ? "বাংলা" :
            page == 1 ? "English" : "কার ও স্বরবর্ণ"));
    title.setTextColor(Color.WHITE);
    title.setTextSize(17);
    title.setGravity(Gravity.CENTER);

    root.addView(title,
            new LinearLayout.LayoutParams(-1,dp(38)));

    for(String[] row : layouts[page]) {

        LinearLayout line = new LinearLayout(this);
        line.setGravity(Gravity.CENTER);

        for(String letter : row) {
            addButton(line,letter,1,() -> type(letter));
        }

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1,0,1);

        params.setMargins(0,dp(2),0,dp(2));
        root.addView(line,params);
    }

    LinearLayout bottom = new LinearLayout(this);
    bottom.setGravity(Gravity.CENTER);

    addButton(bottom,"?123",1,() -> {
        page = 2;
        setInputView(createKeyboard());
    });

    addButton(bottom,"🌐",1,() -> {
        page = (page + 1) % 3;
        setInputView(createKeyboard());
    });

    addButton(bottom,"Space",3,() -> type(" "));

    addButton(bottom,"⌫",1,() -> backspace());

    addButton(bottom,"↵",1,() -> type("\n"));

    root.addView(bottom,
            new LinearLayout.LayoutParams(-1,dp(50)));

    return root;
}

private void addButton(
        LinearLayout parent,
        String text,
        int weight,
        Runnable action) {

    TextView key = new TextView(this);
    key.setText(text);
    key.setTextColor(Color.WHITE);
    key.setTextSize(19);
    key.setTypeface(Typeface.DEFAULT_BOLD);
    key.setGravity(Gravity.CENTER);

    GradientDrawable bg = new GradientDrawable();
    bg.setColor(text.equals("↵")
            ? Color.rgb(255,185,20)
            : Color.rgb(60,62,70));
    bg.setCornerRadius(dp(8));

    key.setBackground(bg);

    LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(0,-1,weight);

    params.setMargins(dp(2),dp(2),dp(2),dp(2));

    parent.addView(key,params);
    key.setOnClickListener(v -> action.run());
}

private void type(String text) {
    InputConnection ic = getCurrentInputConnection();
    if(ic != null) ic.commitText(text,1);
}

private void backspace() {
    InputConnection ic = getCurrentInputConnection();
    if(ic != null) ic.deleteSurroundingText(1,0);
}

}
