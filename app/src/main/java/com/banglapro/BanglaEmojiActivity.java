emojiView.setOnClickListener(v -> {

    String selectedEmoji = emojiView.getText().toString();

    Intent intent = new Intent(
            "com.banglapro.keyboard.EMOJI_SELECTED"
    );

    intent.setPackage(getPackageName());

    intent.putExtra("selected_emoji", selectedEmoji);

    sendBroadcast(intent);

    finish();
});
