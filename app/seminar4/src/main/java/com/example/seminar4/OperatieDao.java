package com.example.seminar4;


import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface OperatieDao {
    @Insert
    void insertOperatie(Operatie operatie);
    @Query("SELECT * FROM Operatie")
    List<Operatie> getAllOperatii();

    @Update
    void update (Operatie operatie);

    @Delete
    void delete(Operatie operatie);
}
