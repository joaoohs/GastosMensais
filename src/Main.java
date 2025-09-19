import model.Usuario;
import service.UsuarioService;

import java.util.Scanner;

public class   Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Usuario usuario = new Usuario("João");
        UsuarioService service = new UsuarioService(usuario);

        int opcao;
        do {
            System.out.println("\n=== Controle de Gastos Mensais ===");
            System.out.println("1. Adicionar gasto");
            System.out.println("2. Listar gastos");
            System.out.println("3. Mostrar total de gastos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Descrição: ");
                    String desc = sc.nextLine();
                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Categoria: ");
                    String cat = sc.nextLine();
                    service.adicionarGasto(desc, valor, cat);
                    break;

                case 2:
                    service.listarGastos();
                    break;

                case 3:
                    System.out.println("Total gasto no mês: R$ " + service.calcularTotal());
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}