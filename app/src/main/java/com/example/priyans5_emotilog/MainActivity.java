package com.example.priyans5_emotilog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.priyans5_emotilog.model.Emotion;
import com.example.priyans5_emotilog.model.EmotiLog;
import com.example.priyans5_emotilog.model.EmotiLogRepository;

/**
 * Main screen for priyans5-EmotiLog.
 * Shows emotion buttons and logs events when they are pressed.
 */
public class MainActivity extends AppCompatActivity {

    private EmotiLog emotiLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Shared log object for the whole app session
        emotiLog = EmotiLogRepository.getInstance().getLog();

        // Emotion buttons
        Button btnHappy = findViewById(R.id.btnHappy);
        Button btnSad = findViewById(R.id.btnSad);
        Button btnAngry = findViewById(R.id.btnAngry);
        Button btnExcited = findViewById(R.id.btnExcited);
        Button btnGrateful = findViewById(R.id.btnGrateful);
        Button btnScared = findViewById(R.id.btnScared);

        // Navigation buttons
        Button btnViewLogs = findViewById(R.id.btnViewLogs);
        Button btnViewSummary = findViewById(R.id.btnViewSummary);

        // Emotion button listeners
        btnHappy.setOnClickListener(v -> logEmotion(Emotion.HAPPY));
        btnSad.setOnClickListener(v -> logEmotion(Emotion.SAD));
        btnAngry.setOnClickListener(v -> logEmotion(Emotion.ANGRY));
        btnExcited.setOnClickListener(v -> logEmotion(Emotion.EXCITED));
        btnGrateful.setOnClickListener(v -> logEmotion(Emotion.GRATEFUL));
        btnScared.setOnClickListener(v -> logEmotion(Emotion.SCARED));


        btnViewLogs.setOnClickListener(v -> {
            android.content.Intent intent =
                    new android.content.Intent(MainActivity.this, EventListActivity.class);
            startActivity(intent);
        });


        btnViewSummary.setOnClickListener(v -> {
            android.content.Intent intent =
                    new android.content.Intent(MainActivity.this, SummaryActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Store a new emotion event and show confirmation.
     */
    private void logEmotion(Emotion emotion) {
        emotiLog.addEvent(emotion);
        Toast.makeText(this, "Logged " + emotion.name(), Toast.LENGTH_SHORT).show();
    }
}
