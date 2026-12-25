package com.banglapro.keyboard;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class BanglaEmojiManager {

    private static final String PREFS = "BanglaEmojiSettings";
    private static final String FAVORITES = "emoji_favorites";
    private static final String RECENTS = "emoji_recent";

    private final Context context;

    public BanglaEmojiManager(Context context) {
        this.context = context.getApplicationContext();
    }

    public static class Category {
        public final String name;
        public final String icon;
        public final List<String> emojis;

        public Category(String name, String icon, String... emojis) {
            this.name = name;
            this.icon = icon;
            this.emojis = Arrays.asList(emojis);
        }
    }

    public List<Category> getCategories() {

        List<Category> categories = new ArrayList<>();

        categories.add(new Category(
                "Smileys", "😀",
                "😀","😃","😄","😁","😆","😅","😂",
                "🤣","😊","😇","🙂","🙃","😉","😍",
                "🥰","😘","😗","😙","😚","😋","😛",
                "😜","🤪","😝","🤑","🤗","🤭","🤫",
                "🤔","🤐","🤨","😐","😑","😶","😏",
                "😒","🙄","😬","🤥","😌","😔","😪",
                "🤤","😴","😷","🤒","🤕","🤢","🤮",
                "🥵","🥶","🥴","😵","🤯","🤠","🥳",
                "😎","🤓","🧐","😕","😟","🙁","☹️",
                "😮","😯","😲","😳","🥺","😦","😧",
                "😨","😰","😥","😢","😭","😱","😖",
                "😣","😞","😓","😩","😫","🥱","😤",
                "😡","😠","🤬","😈","👿","💀","☠️"
        ));

        categories.add(new Category(
                "People", "👋",
                "👋","🤚","🖐️","✋","🖖","👌","🤌",
                "🤏","✌️","🤞","🫰","🤟","🤘","🤙",
                "👈","👉","👆","👇","☝️","👍","👎",
                "✊","👊","🤛","🤜","👏","🙌","👐",
                "🤲","🤝","🙏","✍️","💪","🦾","🦿",
                "🦵","🦶","👂","🦻","👃","🧠","🫀",
                "🫁","🦷","🦴","👀","👁️","👅","👄",
                "👶","🧒","👦","👧","🧑","👨","👩",
                "🧔","👴","👵","🙍","🙎","🙅","🙆",
                "💁","🙋","🧏","🙇","🤦","🤷"
        ));

        categories.add(new Category(
                "Animals", "🐶",
                "🐶","🐱","🐭","🐹","🐰","🦊","🐻",
                "🐼","🐻‍❄️","🐨","🐯","🦁","🐮","🐷",
                "🐸","🐵","🙈","🙉","🙊","🐔","🐧",
                "🐦","🐤","🦆","🦅","🦉","🦇","🐺",
                "🐗","🐴","🦄","🐝","🪱","🐛","🦋",
                "🐌","🐞","🐜","🪰","🪲","🦟","🦗",
                "🕷️","🦂","🐢","🐍","🦎","🦖","🦕",
                "🐙","🦑","🦐","🦞","🦀","🐠","🐟",
                "🐬","🐳","🐋","🦈","🐊","🐅","🐆",
                "🦓","🦍","🦧","🐘","🦛","🦏","🐪",
                "🐫","🦒","🦘","🐃","🐂","🐄","🐎",
                "🐖","🐏","🐑","🐐","🦌","🐕","🐈"
        ));

        categories.add(new Category(
                "Food", "🍔",
                "🍏","🍎","🍐","🍊","🍋","🍌","🍉",
                "🍇","🍓","🫐","🍈","🍒","🍑","🥭",
                "🍍","🥥","🥝","🍅","🍆","🥑","🥦",
                "🥬","🥒","🌶️","🫑","🌽","🥕","🧄",
                "🧅","🥔","🍠","🥐","🥯","🍞","🥖",
                "🧀","🥚","🍳","🧈","🥞","🧇","🥓",
                "🥩","🍗","🍖","🌭","🍔","🍟","🍕",
                "🫓","🥪","🥙","🧆","🌮","🌯","🫔",
                "🥗","🥘","🫕","🍝","🍜","🍲","🍛",
                "🍣","🍱","🥟","🍤","🍙","🍚","🍘",
                "🍥","🥠","🥮","🍢","🍡","🍧","🍨",
                "🍦","🥧","🧁","🍰","🎂","🍮","🍭",
                "🍬","🍫","🍿","🍩","🍪","🌰","🥜",
                "☕","🍵","🧃","🥤","🧋","🍶","🍺"
        ));

        categories.add(new Category(
                "Travel", "🚗",
                "🚗","🚕","🚙","🚌","🚎","🏎️","🚓",
                "🚑","🚒","🚐","🛻","🚚","🚛","🚜",
                "🛵","🏍️","🚲","🛴","🚨","🚔","🚍",
                "🚘","🚖","✈️","🛫","🛬","🛩️","🚁",
                "🚀","🛸","🚢","⛵","🚤","🛥️","🚂",
                "🚆","🚇","🚊","🚉","🚝","🚞","🚋",
                "🏠","🏡","🏢","🏬","🏥","🏦","🏨",
                "🏫","🏰","🗼","🗽","⛪","🕌","🛕",
                "🌋","⛰️","🏔️","🏕️","🏖️","🏝️","🏜️"
        ));

        categories.add(new Category(
                "Activities", "⚽",
                "⚽","🏀","🏈","⚾","🥎","🎾","🏐",
                "🏉","🥏","🎱","🪀","🏓","🏸","🏒",
                "🏑","🥍","🏏","🪃","🥅","⛳","🪁",
                "🏹","🎣","🤿","🥊","🥋","🎽","🛹",
                "🛼","🛷","⛸️","🥌","🎿","⛷️","🏂",
                "🏋️","🤼","🤸","⛹️","🤺","🤾","🏌️",
                "🏇","🧘","🏄","🏊","🚣","🧗","🚴",
                "🎮","🕹️","🎲","♟️","🎯","🎳","🎮",
                "🎨","🎭","🎤","🎧","🎼","🎹","🥁",
                "🎷","🎺","🎸","🪕","🎻","🎬","🎟️"
        ));

        categories.add(new Category(
                "Hearts", "❤️",
                "❤️","🧡","💛","💚","💙","💜","🖤",
                "🤍","🤎","🩷","🩵","🩶","💔","❣️",
                "💕","💞","💓","💗","💖","💘","💝",
                "💟","♥️","❤️‍🔥","❤️‍🩹","💌","💋",
                "💯","💢","💥","💫","💦","💨","💬",
                "💭","💤","✨","🌟","⭐","🔥","⚡"
        ));

        categories.add(new Category(
                "Symbols", "💡",
                "❤️","☑️","✅","❌","❎","➕","➖",
                "➗","✖️","♻️","⚠️","🚫","⛔","🔞",
                "🔴","🟠","🟡","🟢","🔵","🟣","⚫",
                "⚪","🟤","🔺","🔻","🔶","🔷","🔸",
                "🔹","⭐","🌙","☀️","☁️","🌈","☔",
                "💧","❄️","🔥","💡","🔔","🔕","🎵",
                "🎶","©️","®️","™️","🔒","🔓","🔑"
        ));

        return categories;
    }

    public List<String> search(String query) {

        List<String> result = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            return result;
        }

        String q = query.toLowerCase(Locale.ROOT);

        for (Category category : getCategories()) {

            if (category.name.toLowerCase(Locale.ROOT).contains(q)) {
                result.addAll(category.emojis);
                continue;
            }

            // Search by category name.
            // Emoji characters themselves have no universal text name.
        }

        return result;
    }

    public List<String> getFavorites() {
        return readList(FAVORITES);
    }

    public List<String> getRecent() {
        return readList(RECENTS);
    }

    public void addFavorite(String emoji) {

        List<String> list = getFavorites();

        if (!list.contains(emoji)) {
            list.add(0, emoji);
            saveList(FAVORITES, list);
        }
    }

    public void removeFavorite(String emoji) {

        List<String> list = getFavorites();
        list.remove(emoji);
        saveList(FAVORITES, list);
    }

    public void addRecent(String emoji) {

        List<String> list = getRecent();

        list.remove(emoji);
        list.add(0, emoji);

        while (list.size() > 30) {
            list.remove(list.size() - 1);
        }

        saveList(RECENTS, list);
    }

    private List<String> readList(String key) {

        SharedPreferences prefs =
                context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);

        String saved = prefs.getString(key, "");

        List<String> result = new ArrayList<>();

        if (saved != null && !saved.isEmpty()) {
            result.addAll(Arrays.asList(saved.split(",")));
        }

        return result;
    }

    private void saveList(String key, List<String> list) {

        StringBuilder builder = new StringBuilder();

        for (String emoji : list) {

            if (builder.length() > 0) {
                builder.append(",");
            }

            builder.append(emoji);
        }

        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit()
                .putString(key, builder.toString())
                .apply();
    }
}
