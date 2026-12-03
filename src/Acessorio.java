public class Acessorio extends Peca {

    public Acessorio(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidade, estoqueMinimo, estoqueMaximo);
    }

    public void venda() {
        System.out.print("Quantidade vendida de " + getDescricao() + ": ");
        int vendida = teclado.nextInt();

        if (vendida <= 0) {
            System.out.println("Quantidade inválida. Digite um número positivo!");
            return;
        }

        if (vendida > getQuantidade()) {
            System.out.println("Estoque insuficiente. Disponível: " + getQuantidade());
            return;
        }

        setQuantidade(getQuantidade() - vendida);
    }
}