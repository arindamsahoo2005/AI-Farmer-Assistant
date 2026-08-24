package com.arindam.aifarmerassistant.database;

import android.content.Context;

import androidx.room.Room;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HistoryRepository {

    private final AppDatabase database;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public HistoryRepository(Context context) {

        database =
                Room.databaseBuilder(
                        context,
                        AppDatabase.class,
                        "farmer_database"
                ).build();
    }

    public void insert(DiseaseHistory history) {
        executor.execute(() -> database.historyDao().insert(history));
    }

    /**
     * Inserts a report synchronously. Call this only from a background thread.
     * The disease screen uses this before showing the completed result so the
     * newest report is guaranteed to be present when History is opened.
     */
    public void insertBlocking(DiseaseHistory history) {
        database.historyDao().insert(history);
    }

    public List<DiseaseHistory> getAllHistory() {

        return database.historyDao().getAllHistory();
    }

    public void delete(DiseaseHistory history) {

        executor.execute(() ->
                database.historyDao().delete(history));
    }

    public void deleteAll() {

        executor.execute(() ->
                database.historyDao().deleteAll());
    }
}