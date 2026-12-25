package com.banglapro.keyboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BanglaNextWordPrediction {

    private static final Map<String, String[]> predictions =
            new HashMap<>();

    static {

        predictions.put("আমি", new String[]{
                "ভালো", "বাংলা", "তোমাকে"
        });

        predictions.put("তুমি", new String[]{
                "কেমন", "কি", "কোথায়"
        });

        predictions.put("আপনি", new String[]{
                "কেমন", "ভালো", "কি"
        });

        predictions.put("বাংলাদেশ", new String[]{
                "আমার", "একটি", "সুন্দর"
        });

        predictions.put("অনেক", new String[]{
                "ভালো", "সুন্দর", "ধন্যবাদ"
        });

        predictions.put("আজকে", new String[]{
                "আমি", "তুমি", "অনেক"
        });

        predictions.put("আমার", new String[]{
                "নাম", "বন্ধু", "বাংলাদেশ"
        });

        predictions.put("ভালো", new String[]{
                "আছি", "লাগে", "বাসি"
        });

        predictions.put("কেমন", new String[]{
                "আছো", "আছেন", "লাগছে"
        });

        predictions.put("ধন্যবাদ", new String[]{
                "তোমাকে", "আপনাকে", "অনেক"
        });

        predictions.put("শুভ", new String[]{
                "সকাল", "রাত্রি", "জন্মদিন"
        });

        predictions.put("আমি ভালো", new String[]{
                "আছি", "বাসি", "লাগে"
        });

        predictions.put("তুমি কেমন", new String[]{
                "আছো", "আছ"
        });

        predictions.put("অনেক ভালো", new String[]{
                "লাগে", "বাসি"
        });
    }

    private BanglaNextWordPrediction() {
    }

    public static List<String> predict(String previousText) {

        List<String> result = new ArrayList<>();

        if (previousText == null ||
                previousText.trim().isEmpty()) {
            return result;
        }

        String text = previousText.trim();

        String[] words = text.split("\\s+");

        if (words.length >= 2) {

            String lastTwo =
                    words[words.length - 2] + " " +
                    words[words.length - 1];

            String[] twoWordSuggestions =
                    predictions.get(lastTwo);

            if (twoWordSuggestions != null) {
                for (String word : twoWordSuggestions) {
                    result.add(word);
                }
            }
        }

        if (result.isEmpty()) {

            String lastWord = words[words.length - 1];

            String[] suggestions =
                    predictions.get(lastWord);

            if (suggestions != null) {
                for (String word : suggestions) {
                    result.add(word);
                }
            }
        }

        return result;
    }

    public static void addPrediction(
            String previousWord,
            String nextWord) {

        if (previousWord == null ||
                nextWord == null ||
                previousWord.trim().isEmpty() ||
                nextWord.trim().isEmpty()) {
            return;
        }

        String key = previousWord.trim();

        String[] oldWords = predictions.get(key);

        List<String> updated = new ArrayList<>();

        updated.add(nextWord.trim());

        if (oldWords != null) {
            for (String word : oldWords) {
                if (!word.equalsIgnoreCase(nextWord.trim())
                        && updated.size() < 5) {
                    updated.add(word);
                }
            }
        }

        predictions.put(
                key,
                updated.toArray(new String[0])
        );
    }
}
