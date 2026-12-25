package com.banglapro.keyboard;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;

public class BanglaClipboardManager {

    private static final String PREF_NAME = "BanglaClipboard";
    private static final String KEY_HISTORY = "history";
    private static final int MAX_ITEMS = 30;

    private BanglaClipboardManager() {
    }

    public static void add(Context context, String text) {

        if (text == null || text.trim().isEmpty()) {
            return;
        }

        SharedPreferences prefs =
                context.getSharedPreferences(
                        PREF_NAME,
                        Context.MODE_PRIVATE
                );

        List<String> history = getHistory(context);

        history.remove(text);
        history.add(0, text);

        while (history.size() > MAX_ITEMS) {
            history.remove(history.size() - 1);
        }

        prefs.edit()
                .putString(KEY_HISTORY, join(history))
                .apply();
    }

    public static List<String> getHistory(Context context) {

        SharedPreferences prefs =
                context.getSharedPreferences(
                        PREF_NAME,
                        Context.MODE_PRIVATE
                );

        String saved = prefs.getString(KEY_HISTORY, "");

        List<String> history = new ArrayList<>();

        if (saved == null || saved.isEmpty()) {
            return history;
        }

        for (String item : saved.split("\n")) {
            if (!item.isEmpty()) {
                history.add(item);
            }
        }

        return history;
    }

    public static void clear(Context context) {

        context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        ).edit().clear().apply();
    }

    private static String join(List<String> items) {

        StringBuilder builder = new StringBuilder();

        for (String item : items) {

            if (builder.length() > 0) {
                builder.append("\n");
            }

            builder.append(item.replace("\n", " "));
        }

        return builder.toString();
    }
}
