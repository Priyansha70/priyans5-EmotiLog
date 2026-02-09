package com.example.priyans5_emotilog.model;

/**
 * Singleton repository that holds a single EmotiLog instance
 * for the whole app session.
 *
 * Usage:
 *   EmotiLog log = EmotiLogRepository.getInstance().getLog();
 */
public class EmotiLogRepository {

    private static EmotiLogRepository instance;

    private final EmotiLog log;

    private EmotiLogRepository() {
        log = new EmotiLog();
    }

    public static EmotiLogRepository getInstance() {
        if (instance == null) {
            instance = new EmotiLogRepository();
        }
        return instance;
    }

    public EmotiLog getLog() {
        return log;
    }
}
