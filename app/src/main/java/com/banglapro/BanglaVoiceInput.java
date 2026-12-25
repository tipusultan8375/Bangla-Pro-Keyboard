package com.banglapro.keyboard;

import android.content.Context;
import android.content.Intent;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;

import java.util.ArrayList;
import java.util.Locale;

public class BanglaVoiceInput {

    public static Intent createIntent() {

        Intent intent = new Intent(
                RecognizerIntent.ACTION_RECOGNIZE_SPEECH
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                "bn-BD"
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "এখন কথা বলুন..."
        );

        intent.putExtra(
                RecognizerIntent.EXTRA_MAX_RESULTS,
                5
        );

        return intent;
    }

    public static boolean isAvailable(Context context) {

        return SpeechRecognizer.isRecognitionAvailable(context);
    }

    public static String getFirstResult(Intent data) {

        if (data == null) {
            return "";
        }

        ArrayList<String> results = data.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
        );

        if (results == null || results.isEmpty()) {
            return "";
        }

        return results.get(0);
    }
}
