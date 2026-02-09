package com.example.priyans5_emotilog;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.priyans5_emotilog.model.EmotiLog;
import com.example.priyans5_emotilog.model.EmotiLogRepository;
import com.example.priyans5_emotilog.model.Emotion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Shows counts of how many times each emotion was logged today.
 */
public class SummaryActivity extends AppCompatActivity {

    private EmotiLog emotiLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        emotiLog = EmotiLogRepository.getInstance().getLog();

        ListView listView = findViewById(R.id.listSummary);

        Map<Emotion, Integer> summary = emotiLog.getSummaryForToday();

        List<String> displayItems = new ArrayList<>();
        for (Emotion emotion : Emotion.values()) {
            int count = summary.get(emotion);
            String emoji = getEmojiForEmotion(emotion);
            String line = emoji + " " + emotion.name() + ": " + count;
            displayItems.add(line);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                displayItems
        );
        listView.setAdapter(adapter);
    }

    private String getEmojiForEmotion(Emotion emotion) {
        switch (emotion) {
            case HAPPY:
                return "😊";
            case SAD:
                return "😢";
            case ANGRY:
                return "😡";
            case EXCITED:
                return "🤩";
            case GRATEFUL:
                return "🙏";
            case SCARED:
                return "😨";
            default:
                return "🙂";
        }
    }
}

