package com.salihcan.reconscope.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface SearchDao {

    @Insert
    void insert(SearchEntity entity);

    // En yeni ustte. LiveData sayesinde liste otomatik guncellenir.
    @Query("SELECT * FROM searches ORDER BY timestamp DESC")
    LiveData<List<SearchEntity>> getAll();

    @Query("DELETE FROM searches")
    void clearAll();
}