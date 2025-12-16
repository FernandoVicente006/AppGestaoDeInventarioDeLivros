package org.example.livros;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import org.example.livros.Livro;   // ← este import é necessário


public class MainController {

    @FXML private TextField txtId;
    @FXML private TextField txtTitulo;
    @FXML private TextField txtAutor;
    @FXML private TextField txtAno;

    @FXML private TableView<Livro> tabelaLivros;
    @FXML private TableColumn<Livro, Integer> colId;
    @FXML private TableColumn<Livro, String> colTitulo;
    @FXML private TableColumn<Livro, String> colAutor;
    @FXML private TableColumn<Livro, Integer> colAno;

    private ObservableList<Livro> listaLivros;
    private Inventario inventario;

    @FXML
    public void initialize() {
        inventario = new Inventario();
        listaLivros = FXCollections.observableArrayList(inventario.carregar());

        colId.setCellValueFactory(data -> data.getValue().idProperty().asObject());
        colTitulo.setCellValueFactory(data -> data.getValue().tituloProperty());
        colAutor.setCellValueFactory(data -> data.getValue().autorProperty());
        colAno.setCellValueFactory(data -> data.getValue().anoProperty().asObject());

        tabelaLivros.setItems(listaLivros);
    }

    @FXML
    public void adicionarLivro() {
        try {
            int id = Integer.parseInt(txtId.getText());

            // Verifica ID duplicado
            for (Livro l : listaLivros) {
                if (l.getId() == id) {
                    mostrarAlerta("Erro", "ID já existe!");
                    return;
                }
            }

            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();
            int ano = Integer.parseInt(txtAno.getText());

            if(titulo.isEmpty() || autor.isEmpty()) {
                mostrarAlerta("Erro", "Todos os campos devem ser preenchidos");
                return;
            }

            Livro livro = new Livro(id, titulo, autor, ano);
            listaLivros.add(livro);
            inventario.salvar(listaLivros);

            limparCampos();
        } catch (NumberFormatException e) {
            mostrarAlerta("Erro", "ID e Ano devem ser números");
        }
    }

    @FXML
    public void removerLivro() {
        Livro livroSelecionado = tabelaLivros.getSelectionModel().getSelectedItem();
        if (livroSelecionado != null) {
            listaLivros.remove(livroSelecionado);
            inventario.salvar(listaLivros);
        }
    }

    private void limparCampos() {
        txtId.clear();
        txtTitulo.clear();
        txtAutor.clear();
        txtAno.clear();
    }

    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(msg);
        alert.show();
    }
}