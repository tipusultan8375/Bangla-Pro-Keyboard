private void updateSuggestions() {

    if (suggestionRow == null) return;

    suggestionRow.removeAllViews();

    // English phonetic typing suggestions
    if (englishMode && phoneticBuffer.length() > 0) {

        String prefix = phoneticBuffer.toString().toLowerCase();

        List<String> suggestions = new ArrayList<>();

        for (Map.Entry<String, String> entry : dictionary.entrySet()) {
            if (entry.getKey().startsWith(prefix)
                    && !suggestions.contains(entry.getValue())) {
                suggestions.add(entry.getValue());
            }
        }

        String corrected = BanglaAutoCorrect.correct(prefix);

        if (!corrected.equals(prefix)) {
            suggestions.add(0, corrected);
        }

        int count = 0;

        for (String word : suggestions) {
            if (count >= 3) break;

            addSuggestion(word, () -> selectSuggestion(word));
            count++;
        }

        if (count == 0) {
            addSuggestion("লিখুন...", () -> {});
        }

        return;
    }

    // Predict next words from text before cursor
    InputConnection connection = getCurrentInputConnection();

    if (connection != null) {

        CharSequence before =
                connection.getTextBeforeCursor(100, 0);

        if (before != null) {

            String text = before.toString().trim();

            List<String> predictions =
                    BanglaNextWordPrediction.predict(text);

            int count = 0;

            for (String word : predictions) {

                if (count >= 3) break;

                addSuggestion(word, () -> {
                    commitText(word + " ");
                    updateSuggestions();
                });

                count++;
            }

            if (count > 0) return;
        }
    }

    addSuggestion("বাংলা", () -> {});
    addSuggestion("English", () -> {});
    addSuggestion("😊", () -> commitText("😊"));
}
