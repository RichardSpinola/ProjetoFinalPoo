public class Acessorio extends Peca {

    public Acessorio(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
    }

    public void venda() {
        System.out.print("Quantidade vendida de " + getDescricao() + ": ");
        if (!teclado.hasNextInt()) { // esse .hasNextInt() ele verifica se o valor é um int
            teclado.nextLine(); // limpa o valor digitado 
            System.out.println("Quantidade inválida. Digite um valor válido!");
            return;
        }

        int vendida = teclado.nextInt();
        teclado.nextLine();
       
        if (vendida <= 0) {
            System.out.println("Quantidade inválida. Digite um numero positivo!");
            return;
        }

        if (vendida > getQuantidade()) {
            System.out.println("Estoque insuficiente. Disponível: " + getQuantidade());
            return;
        }

        setQuantidade(getQuantidade() - vendida);
    }
}