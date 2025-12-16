package org.example.livros;

import java.io.Serializable;

public class LivroSerializable implements Serializable {
    private int id;
    private String titulo;
    private String autor;
    private int ano;

    public LivroSerializable(int id, String titulo, String autor, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAno() { return ano; }
}
