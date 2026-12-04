import java.util.InputMismatchException;

public class App {
    public static void main(String[] args) throws Exception {
        int opcao;
        boolean sair = false;
        Peca[] roupasPeca = new Peca[5];

        roupasPeca[0] = new Acessorio("Cinto", 20, 10, 30);
        roupasPeca[1] = new RoupaTamanhoUnico("Saia", 10, 5, 20);
        roupasPeca[2] = new RoupaPMG("Camisa", 30, 40, 35, 20, 50);
        roupasPeca[3] = new Acessorio("Chapeu", 20, 10, 35);
        roupasPeca[4] = new RoupaTamanhoUnico("Moletom", 15, 5, 40);

        System.out.println("===== CONTROLE DE ESTOQUE =====");
        Thread.sleep(2000);

        do {
            System.out.println(" 1 - " + roupasPeca[0].getDescricao());
            System.out.println(" 2 - " + roupasPeca[1].getDescricao());
            System.out.println(" 3 - " + roupasPeca[2].getDescricao());
            System.out.println(" 4 - " + roupasPeca[3].getDescricao());
            System.out.println(" 5 - " + roupasPeca[4].getDescricao());
            System.out.println(" 6 - Sair do sistema");
            Thread.sleep(300);

            System.out.println("===============================");
            System.out.print("Escolha uma opção: ");
            try {
                opcao = Peca.teclado.nextInt();
            } catch (InputMismatchException e) {
                opcao = -1;
                Peca.teclado.nextLine();
            }
            switch (opcao) {
            case 1:

                try {
                    roupasPeca[0].venda();
                    roupasPeca[0].reposicaoEstoque();
                    System.out.println("===============================");
                    System.out.println("Estoque Atualizado: \n " + roupasPeca[0]);
                    System.out.println("===============================");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Tente de novo.");
                    Peca.teclado.nextLine();
                    System.out.println("===============================");
                }
                break;

            case 2:
                try {
                    roupasPeca[1].venda();
                    roupasPeca[1].reposicaoEstoque();
                    System.out.println("===============================");
                    System.out.println("Estoque Atualizado: \n " + roupasPeca[1]);
                    System.out.println("===============================");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Tente de novo.");
                    Peca.teclado.nextLine();
                    System.out.println("===============================");
                }

                break;
            case 3:
                try {
                    roupasPeca[2].venda();
                    roupasPeca[2].reposicaoEstoque();
                    System.out.println("===============================");
                    System.out.println("Estoque Atualizado: \n " + roupasPeca[2]);
                    System.out.println("===============================");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Tente de novo.");
                    Peca.teclado.nextLine();
                    System.out.println("===============================");
                }

                break;
            case 4:
                try {
                    roupasPeca[3].venda();
                    roupasPeca[3].reposicaoEstoque();
                    System.out.println("===============================");
                    System.out.println("Estoque Atualizado: \n " + roupasPeca[3]);
                    System.out.println("===============================");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Tente de novo.");
                    Peca.teclado.nextLine();
                    System.out.println("===============================");
                }

                break;
            case 5:
                try {
                    roupasPeca[4].venda();
                    roupasPeca[4].reposicaoEstoque();
                    System.out.println("===============================");
                    System.out.println("Estoque Atualizado: \n " + roupasPeca[4]);
                    System.out.println("===============================");
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Tente de novo.");
                    Peca.teclado.nextLine();
                    System.out.println("===============================");
                }

                break;
            case 6:
                sair = true;
                Thread.sleep(1500);
                limparTela();
                System.out.println("======== ESTOQUE FINAL ========");
                for (int i = 0; i < roupasPeca.length; i++) {
                    System.out.println(roupasPeca[i]);
                }
                System.out.println("===============================");
                System.out.println("Saindo do programa...");
                break;

            default:
                System.out.println("===============================");
                System.out.println("Opção inválida! Escolha de 1 a 6.");
                System.out.println("===============================");
                break;
            }
        } while (!sair);

    }
    public static void limparTela(){
        for (int i = 0; i < 50; i++) {
            System.out.println(" ");
        }
    }

}