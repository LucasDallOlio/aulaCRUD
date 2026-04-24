package com.senai.aulacrud.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.senai.aulacrud.dao.AlunoDAO;
import com.senai.aulacrud.model.Aluno;

@Database(entities = {Aluno.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    public abstract AlunoDAO alunoDAO();

    private static AppDatabase INSTANCE;

    public static AppDatabase getDatabase(Context context){

        if (INSTANCE == null){
            INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                    AppDatabase.class,
                    "banco_alunos").allowMainThreadQueries().build();
        }

        return INSTANCE;
    }
}
