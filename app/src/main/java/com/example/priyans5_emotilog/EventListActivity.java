package com.example.priyans5_emotilog;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.priyans5_emotilog.model.EmotiEvent;
import com.example.priyans5_emotilog.model.EmotiLog;
import com.example.priyans5_emotilog.model.EmotiLogRepository;
import com.example.priyans5_emotilog.model.Emotion;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Shows all logged emotion events.
 */
public class EventListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);

        EmotiLog emotiLog = EmotiLogRepository.getInstance().getLog();

        ListView listView = findViewById(R.id.listEvents);
        List<String> items = new ArrayList<>();

        // Format time for display
        DateFormat dateFormat = android.text.format.DateFormat.getDateFormat(this);
        DateFormat timeFormat = android.text.format.DateFormat.getTimeFormat(this);

        for (EmotiEvent event : emotiLog.getEvents()) {
            Emotion emotion = event.getEmotion();
            long timeMillis = event.getTimestampMillis();
            Date date = new Date(timeMillis);

            String emoji = getEmoji(emotion);
            String text = emoji + " " + emotion.name()
                    + " — " + dateFormat.format(date) + " " + timeFormat.format(date);

            items.add(text);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);
    }

    private String getEmoji(Emotion e) {
        switch (e) {
            case HAPPY: return "😊";
            case SAD: return "😢";
            case ANGRY: return "😡";
            case EXCITED: return "🤩";
            case GRATEFUL: return "🙏";
            case SCARED: return "😨";
        }
        return "🙂";
    }
}
