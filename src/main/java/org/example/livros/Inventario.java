package org.example.livros;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Inventario {

    private final String arquivo = "livros.dat";

    public void salvar(List<Livro> livros) {
        List<LivroSerializable> listaSalvar = new ArrayList<>();
        for (Livro l : livros) {
            listaSalvar.add(new LivroSerializable(
                    l.getId(),
                    l.getTitulo(),
                    l.getAutor(),
                    l.getAno()
            ));
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(listaSalvar);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public List<Livro> carregar() {
        List<Livro> livros = new ArrayList<>();
        File file = new File(arquivo);
        if (!file.exists()) return livros;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            List<LivroSerializable> listaCarregada = (List<LivroSerializable>) ois.readObject();
            for (LivroSerializable l : listaCarregada) {
                livros.add(new Livro(
                        l.getId(),      // valor primitivo int
                        l.getTitulo(),  // valor String
                        l.getAutor(),   // valor String
                        l.getAno()      // valor primitivo int
                ));
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return livros;
    }

}
