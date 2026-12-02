package com.example.seminar4;

import androidx.room.Database;
import androidx.room.RoomDatabase;


@Database(entities = {Operatie.class}, version = 1)
public abstract class OperatieDatabase extends RoomDatabase {
    public abstract OperatieDao operatieDao();
}
