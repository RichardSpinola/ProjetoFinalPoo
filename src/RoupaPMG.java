public class RoupaPMG extends Peca {
    private int quantidadeP;
    private int quantidadeM;
    private int quantidadeG;

    public RoupaPMG(String descricao, int quantidadeP, int quantidadeM, int quantidadeG, int estoqueMinimo, int estoqueMaximo) {
        super(descricao, quantidadeP + quantidadeM + quantidadeG, estoqueMinimo, estoqueMaximo);
        this.quantidadeP = quantidadeP;
        this.quantidadeM = quantidadeM;
        this.quantidadeG = quantidadeG;
    }

    public void venda() {
        System.out.print("Tamanho de " + getDescricao() + ":\n1 - P\n2 - M\n3 - G\n Opção: ");
        int tamanho = teclado.nextInt();
        switch (tamanho) {
            case 1:
                if (quantidadeP <= 0) {
                    System.out.println("Estoque esgotado para o tamanho P");
                    return;
                }
                quantidadeP--;
                break;
            case 2:
                if (quantidadeM <= 0) {
                    System.out.println("Estoque esgotado para o tamanho M");
                    return;
                }
                quantidadeM--;
                break;
            case 3:
                if (quantidadeG <= 0) {
                    System.out.println("Estoque esgotado para o tamanho G");
                    return;
                }
                quantidadeG--;
                break;
            default:
                System.out.println("Valor inválido. Digite um valor válido");
        }
    }

    public void reposicaoEstoque() {
        if (quantidadeP < getEstoqueMinimo()) {
            quantidadeP = getEstoqueMaximo();
        }
        if (quantidadeM < getEstoqueMinimo()) {
            quantidadeM = getEstoqueMaximo();
        }
        if (quantidadeG < getEstoqueMinimo()) {
            quantidadeG = getEstoqueMaximo();
        }
    }

    public int getQuantidade() {
        return quantidadeP + quantidadeM + quantidadeG;
    }

    public int getQuantidadeP() {
        return quantidadeP;
    }

    public int getQuantidadeM() {
        return quantidadeM;
    }

    public int getQuantidadeG() {
        return quantidadeG;
    }

    public String toString() {
        return getDescricao() + " - Estoque P: " + quantidadeP +
                ", M: " + quantidadeM +
                ", G: " + quantidadeG +
                " (min: " + getEstoqueMinimo() +
                ", max: " + getEstoqueMaximo() + ")";
    }
}