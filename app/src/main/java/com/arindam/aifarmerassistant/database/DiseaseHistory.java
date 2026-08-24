package com.arindam.aifarmerassistant.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "history")
public class DiseaseHistory {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String crop;

    public String disease;

    public String report;

    public long timestamp;
}