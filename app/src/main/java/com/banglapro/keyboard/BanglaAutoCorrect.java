package com.banglapro.keyboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BanglaAutoCorrect {

    private static final Map<String, String> corrections =
            new HashMap<>();

    static {
        // Common English spelling corrections
        corrections.put("teh", "the");
        corrections.put("adn", "and");
        corrections.put("taht", "that");
        corrections.put("hte", "the");
        corrections.put("recieve", "receive");
        corrections.put("becuase", "because");
        corrections.put("definately", "definitely");
        corrections.put("seperate", "separate");
        corrections.put("thier", "their");
        corrections.put("freind", "friend");
        corrections.put("goverment", "government");
        corrections.put("woudl", "would");
        corrections.put("shoudl", "should");
        corrections.put("dont", "don't");
        corrections.put("doesnt", "doesn't");
        corrections.put("cant", "can't");
        corrections.put("wont", "won't");
        corrections.put("im", "I'm");
        corrections.put("ive", "I've");
        corrections.put("ill", "I'll");
    }

    private BanglaAutoCorrect() {
        // Utility class
    }

    public static String correct(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }

        String corrected = corrections.get(word.toLowerCase());

        if (corrected == null) {
            return word;
        }

        if (Character.isUpperCase(word.charAt(0))) {
            return Character.toUpperCase(corrected.charAt(0))
                    + corrected.substring(1);
        }

        return corrected;
    }

    public static List<String> getSuggestions(String word) {
        List<String> suggestions = new ArrayList<>();

        if (word == null || word.trim().isEmpty()) {
            return suggestions;
        }

        String corrected = correct(word);

        if (!corrected.equals(word)) {
            suggestions.add(corrected);
        }

        suggestions.add(word);

        return suggestions;
    }

    public static boolean hasCorrection(String word) {
        if (word == null) {
            return false;
        }

        return corrections.containsKey(word.toLowerCase());
    }
}
