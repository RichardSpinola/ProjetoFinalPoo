import java.util.Scanner;

public abstract class Peca {
    protected static final Scanner teclado = new Scanner(System.in);

    private String descricao;
    private int quantidade;
    private int estoqueMinimo;
    private int estoqueMaximo;

    public Peca(String descricao, int quantidade, int estoqueMinimo, int estoqueMaximo) {
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.estoqueMinimo = estoqueMinimo;
        this.estoqueMaximo = estoqueMaximo;
    }

    public abstract void venda();

    public void reposicaoEstoque() {
        if (quantidade < estoqueMinimo) {
            quantidade = estoqueMaximo;
        }
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao.isBlank()) {
            System.out.println("Descrição vazio, por favor digite uma descrição texto!");
            return;
        }
        this.descricao = descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Valor inválido. Digite um valor positivo!");
            return;
        }
        this.quantidade = quantidade;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        if (estoqueMinimo < 0 || estoqueMinimo > estoqueMaximo) {
            System.out.println("Estoque mínimo inválido. Digite valor válido!");
            return;
        }
        this.estoqueMinimo = estoqueMinimo;
    }

    public int getEstoqueMaximo() {
        return estoqueMaximo;
    }

    public void setEstoqueMaximo(int estoqueMaximo) {
        if (estoqueMaximo < estoqueMinimo) {
            System.out.println("Estoque máximo inválido. Digite um valor válido!");
            return;
        }
        this.estoqueMaximo = estoqueMaximo;
    }

    public String toString() {
        return descricao + " - Estoque: " + quantidade + " (min: " + estoqueMinimo + ", max: " + estoqueMaximo + ")";
    }
}