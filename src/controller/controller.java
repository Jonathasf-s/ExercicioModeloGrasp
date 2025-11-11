package controller;

import model.Usuario;
import view.UsuarioView;

public class UsuarioController {
    private UsuarioView view;

    public UsuarioController(UsuarioView view) {
        this.view = view;
    }

    public void cadastrarUsuario() {
        String nome = view.getNome();
        int idade = view.getIdade();

        Usuario usuario = new Usuario(nome, idade);
        view.mostrarUsuario(usuario.getNome(), usuario.getIdade());
    }

    public static void main(String[] args) {
        UsuarioView view = new UsuarioView();
        UsuarioController controller = new UsuarioController(view);
        controller.cadastrarUsuario();
    }
}
