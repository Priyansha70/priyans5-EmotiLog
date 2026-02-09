package com.example.priyans5_emotilog.model;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class EmotiLog {

    private final List<EmotiEvent> events = new ArrayList<>();


    public void addEvent(Emotion emotion) {
        long now = System.currentTimeMillis();
        EmotiEvent event = new EmotiEvent(emotion, now);
        events.add(event);
    }


    public List<EmotiEvent> getEvents() {
        return Collections.unmodifiableList(events);
    }

    /**
     * Compute a summary (counts per emotion) for all events that happened today.
     */
    public Map<Emotion, Integer> getSummaryForToday() {
        Calendar today = Calendar.getInstance();
        int year = today.get(Calendar.YEAR);
        int month = today.get(Calendar.MONTH);
        int day = today.get(Calendar.DAY_OF_MONTH);

        return getSummaryForDate(year, month, day);
    }

    /**
     * Compute a summary (counts per emotion) for events on a specific calendar date.
     */
    public Map<Emotion, Integer> getSummaryForDate(int year, int month, int dayOfMonth) {
        Map<Emotion, Integer> counts = new HashMap<>();

        // Initialize all emotions with 0
        for (Emotion e : Emotion.values()) {
            counts.put(e, 0);
        }

        Calendar cal = Calendar.getInstance();

        for (EmotiEvent event : events) {
            long timeMillis = event.getTimestampMillis();
            cal.setTimeInMillis(timeMillis);

            int eYear = cal.get(Calendar.YEAR);
            int eMonth = cal.get(Calendar.MONTH);
            int eDay = cal.get(Calendar.DAY_OF_MONTH);

            if (eYear == year && eMonth == month && eDay == dayOfMonth) {
                Emotion emotion = event.getEmotion();
                int oldCount = counts.get(emotion);
                counts.put(emotion, oldCount + 1);
            }
        }

        return counts;
    }
}
