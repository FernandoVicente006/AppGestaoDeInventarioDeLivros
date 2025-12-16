package org.example.livros;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;

public class Livro {

    private IntegerProperty id;
    private StringProperty titulo;
    private StringProperty autor;
    private IntegerProperty ano;

    public Livro(int id, String titulo, String autor, int ano) {
        this.id = new SimpleIntegerProperty(id);
        this.titulo = new SimpleStringProperty(titulo);
        this.autor = new SimpleStringProperty(autor);
        this.ano = new SimpleIntegerProperty(ano);
    }

    public IntegerProperty idProperty() { return id; }
    public StringProperty tituloProperty() { return titulo; }
    public StringProperty autorProperty() { return autor; }
    public IntegerProperty anoProperty() { return ano; }

    public int getId() { return id.get(); }
    public String getTitulo() { return titulo.get(); }
    public String getAutor() { return autor.get(); }
    public int getAno() { return ano.get(); }

    public void setId(int id) { this.id.set(id); }
    public void setTitulo(String titulo) { this.titulo.set(titulo); }
    public void setAutor(String autor) { this.autor.set(autor); }
    public void setAno(int ano) { this.ano.set(ano); }
}
