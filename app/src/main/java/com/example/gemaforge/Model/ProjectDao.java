package com.example.gemaforge.Model;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ProjectDao {
        @Insert
    void insert (Project project);

        @Query("SELECT * FROM projects ORDER BY id DESC")
        LiveData<List<Project>> getProjects();


    @Query("DELETE FROM projects")
    void deleteProjects();
}
