package com.arindam.aifarmerassistant.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface HistoryDao {

    @Insert
    void insert(DiseaseHistory history);

    @Delete
    void delete(DiseaseHistory history);

    @Query("SELECT * FROM history ORDER BY timestamp DESC")
    List<DiseaseHistory> getAllHistory();

    @Query("DELETE FROM history")
    void deleteAll();
}