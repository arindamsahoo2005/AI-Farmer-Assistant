package com.arindam.aifarmerassistant.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(
        entities = {DiseaseHistory.class},
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract HistoryDao historyDao();

}