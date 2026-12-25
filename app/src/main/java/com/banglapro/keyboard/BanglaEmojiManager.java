package com.banglapro.keyboard;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class BanglaEmojiManager {

    private static final String PREFS = "BanglaEmojiSettings";
    private static final String FAVORITES = "favorites";
    private static final String RECENTS = "recent";

    private static Context appContext;

    private BanglaEmojiManager() {
    }

    public static void initialize(Context context) {
        appContext = context.getApplicationContext();
    }

    private static SharedPreferences getPrefs() {
        if (appContext == null) {
            throw new IllegalStateException(
                    "BanglaEmojiManager.initialize(context) must be called first."
            );
        }

        return appContext.getSharedPreferences(
                PREFS, Context.MODE_PRIVATE
        );
    }

    public static class Category {
        public String name;
        public String icon;
        public String[] emojis;

        public Category(
                String name,
                String icon,
                String[] emojis
        ) {
            this.name = name;
            this.icon = icon;
            this.emojis = emojis;
        }
    }

    public static List<Category> getCategories() {

        List<Category> list = new ArrayList<>();

        list.add(new Category("Smileys", "😀",
                new String[]{"😀","😃","😄","😁","😂","🤣","😊","😍","🥰","😘","😎","🥳"}));

        list.add(new Category("People", "👋",
                new String[]{"👋","👍","👎","👏","🙏","💪","🤝","🫶","🤗","👌","✌️"}));

        list.add(new Category("Animals", "🐱",
                new String[]{"🐶","🐱","🐭","🐹","🐰","🦊","🐻","🐼","🐯","🦁","🐸","🐵"}));

        list.add(new Category("Food", "🍔",
                new String[]{"🍎","🍊","🍇","🍉","🍓","🍕","🍔","🍟","🍩","🎂","☕"}));

        list.add(new Category("Travel", "🚗",
                new String[]{"🚗","🚕","🚌","🚎","🚲","✈️","🚀","🚢","🏠","🌍"}));

        list.add(new Category("Activities", "⚽",
                new String[]{"⚽","🏀","🏏","🎮","🎯","🎸","🎤","🏆","🎉","🎊"}));

        list.add(new Category("Hearts", "❤️",
                new String[]{"❤️","🧡","💛","💚","💙","💜","🖤","🤍","💔","💕","💖"}));

        list.add(new Category("Symbols", "✨",
                new String[]{"⭐","🌟","✨","🔥","💯","✅","❌","⚡","☀️","🌈"}));

        return list;
    }

    public static void addRecent(String emoji) {

        if (emoji == null || emoji.isEmpty()) return;

        List<String> list = getRecent();

        list.remove(emoji);
        list.add(0, emoji);

        while (list.size() > 50) {
            list.remove(list.size() - 1);
        }

        saveList(RECENTS, list);
    }

    public static List<String> getRecent() {
        return readList(RECENTS);
    }

    public static void addFavorite(String emoji) {

        if (emoji == null || emoji.isEmpty()) return;

        List<String> list = getFavorites();

        if (!list.contains(emoji)) {
            list.add(emoji);
            saveList(FAVORITES, list);
        }
    }

    public static void removeFavorite(String emoji) {

        List<String> list = getFavorites();

        list.remove(emoji);

        saveList(FAVORITES, list);
    }

    public static List<String> getFavorites() {
        return readList(FAVORITES);
    }

    public static List<String> search(String query) {

        List<String> results = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            return results;
        }

        String search = query.trim().toLowerCase();

        for (Category category : getCategories()) {

            if (category.name.toLowerCase().contains(search)) {
                results.addAll(Arrays.asList(category.emojis));
            }
        }

        return results;
    }

    private static void saveList(
            String key,
            List<String> list
    ) {
        Set<String> set = new LinkedHashSet<>(list);

        getPrefs().edit()
                .putString(key, android.text.TextUtils.join(",", set))
                .apply();
    }

    private static List<String> readList(String key) {

        String data = getPrefs().getString(key, "");

        List<String> list = new ArrayList<>();

        if (data == null || data.isEmpty()) {
            return list;
        }

        list.addAll(Arrays.asList(data.split(",")));

        return list;
    }
}
