package view;

import java.util.Scanner;

public class UsuarioView {
    Scanner scanner = new Scanner(System.in);

    public String getNome() {
        System.out.print("Digite o nome do usuário: ");
        return scanner.nextLine();
    }

    public int getIdade() {
        System.out.print("Digite a idade: ");
        return scanner.nextInt();
    }

    public void mostrarUsuario(String nome, int idade) {
        System.out.println("Usuário cadastrado: " + nome + " (" + idade + " anos)");
    }
}
