package com.salihcan.reconscope.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Bir arastirma kaydi = tablodaki bir satir.
@Entity(tableName = "searches")
public class SearchEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String query;     // ne sorgulandi
    public String result;    // sonuc ozeti
    public long timestamp;   // ne zaman (milisaniye)
}