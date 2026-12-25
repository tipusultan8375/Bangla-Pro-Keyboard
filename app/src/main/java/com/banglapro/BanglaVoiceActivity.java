package com.banglapro.keyboard;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.speech.RecognizerIntent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class BanglaVoiceActivity extends Activity {

    private static final int REQUEST_VOICE = 1001;

    private String selectedLanguage = "bn-BD";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        showLanguageSelection();
    }

    private void showLanguageSelection() {

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(Color.rgb(12, 12, 12));

        TextView title = new TextView(this);
        title.setText("🎤 Voice Typing");
        title.setTextColor(Color.rgb(57, 255, 20));
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);

        layout.addView(title);

        Button bangla = createButton("বাংলা");
        Button english = createButton("English");

        layout.addView(bangla);
        layout.addView(english);

        bangla.setOnClickListener(v -> {
            selectedLanguage = "bn-BD";
            startVoiceRecognition();
        });

        english.setOnClickListener(v -> {
            selectedLanguage = "en-US";
            startVoiceRecognition();
        });

        setContentView(layout);
    }

    private Button createButton(String text) {

        Button button = new Button(this);
        button.setText(text);
        button.setTextColor(Color.rgb(57, 255, 20));
        button.setBackgroundColor(Color.rgb(38, 38, 38));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, 60
                );

        params.setMargins(0, 15, 0, 15);
        button.setLayoutParams(params);

        return button;
    }

    private void startVoiceRecognition() {

        Intent intent = new Intent(
                RecognizerIntent.ACTION_RECOGNIZE_SPEECH
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                selectedLanguage
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                selectedLanguage.equals("bn-BD")
                        ? "বাংলায় কথা বলুন"
                        : "Speak in English"
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_MAX_RESULTS,
                5
        );

        try {
            startActivityForResult(intent, REQUEST_VOICE);
        } catch (Exception e) {
            Toast.makeText(
                    this,
                    "Voice Recognition পাওয়া যায়নি",
                    Toast.LENGTH_LONG
            ).show();
            finish();
        }
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_VOICE
                && resultCode == RESULT_OK
                && data != null) {

            ArrayList<String> results =
                    data.getStringArrayListExtra(
                            RecognizerIntent.EXTRA_RESULTS
                    );

            if (results != null && !results.isEmpty()) {

                Intent broadcast = new Intent(
                        getPackageName() + ".VOICE_RESULT"
                );

                broadcast.setPackage(getPackageName());

                broadcast.putExtra(
                        "voice_text",
                        results.get(0)
                );

                sendBroadcast(broadcast);
            }
        }

        finish();
    }
}
