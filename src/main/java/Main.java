import config.Conexao;
import dao.AlunoDAO;
import dao.UsuarioDAO;

import java.sql.Connection;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = Conexao.conectar()) {
            if (conn != null) {
                System.out.println("Conexão realizada com sucesso!");

                Scanner sc = new Scanner(System.in);

                System.out.println("=== MENU ===");
                System.out.println("1 - Cadastrar Usuário");
                System.out.println("2 - Cadastrar Aluno");
                System.out.print("Escolha uma opção: ");
                int opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o nome:");
                        String nome = sc.nextLine();

                        System.out.print("Digite o email:");
                        String email = sc.nextLine();

                        UsuarioDAO usuarioDAO = new UsuarioDAO();
                        usuarioDAO.inserir(nome, email);
                        break;

                    case 2:
                        System.out.print("Digite o nome:");
                        String nomeAluno = sc.nextLine();

                        System.out.print("Digite a matricula:");
                        String matricula = sc.nextLine();

                        System.out.print("Digite o curso:");
                        String curso = sc.nextLine();

                        AlunoDAO alunoDAO = new AlunoDAO();

                        sc.close();
                        break;
                }

            } else {
                System.out.println("Falha na conexão.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}