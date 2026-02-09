package com.example.priyans5_emotilog.model;

/**
 * One logged emotion event, with its timestamp.
 * For simplicity, we store time as milliseconds since epoch (System.currentTimeMillis()).
 */
public class EmotiEvent {

    private Emotion emotion;
    private long timestampMillis;  // time in ms since January 1, 1970

    public EmotiEvent(Emotion emotion, long timestampMillis) {
        this.emotion = emotion;
        this.timestampMillis = timestampMillis;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public long getTimestampMillis() {
        return timestampMillis;
    }
}
