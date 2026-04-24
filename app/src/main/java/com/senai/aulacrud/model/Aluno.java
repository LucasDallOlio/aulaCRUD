package com.senai.aulacrud.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "alunos")

public class Aluno {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nome;
    private String curso;
    private int idade;

    public Aluno(String curso, String nome, int idade) {
        this.curso = curso;
        this.nome = nome;
        this.idade = idade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
