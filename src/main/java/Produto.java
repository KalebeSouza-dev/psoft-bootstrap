public class Produto implements ProdutoComposite {
    private String nome;
    private String descricao;
    private double preco;
    private TipoProduto tipoProduto;

    public Produto(String nome, String descricao, double preco, TipoProduto tipoProduto) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome nao pode ser nulo ou em branco");
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descricao nao pode ser nula ou em branco");
        if (!Double.isFinite(preco) || preco < 0) throw new IllegalArgumentException("Preco deve ser nao negativo e finito");
        if (tipoProduto == null) throw new IllegalArgumentException("Tipo do produto nao pode ser nulo");

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.tipoProduto = tipoProduto;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public TipoProduto getTipoProduto() {
        return tipoProduto;
    }

    @Override
    public double consultarPreco() {
        return preco;
    }

    @Override
    public String exibirProduto() {
        return nome + " [" + tipoProduto + "] - " + descricao
                + " | preco: R$ " + String.format("%.2f", consultarPreco());
    }
}
