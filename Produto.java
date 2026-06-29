public class Produto {

    // Peça vendida pela loja. Esses campos alimentam a venda, o XML e o DANFE.

    private String codigo;
    private String descricao;
    private String marca;
    private String categoria;
    private String ncm;
    private String unidade;
    private double precoCompra;
    private double preco;
    private int estoque;
    private int estoqueMinimo;
    private String imagem;

    // Atalho usado na carga inicial de peças.
    public Produto(String codigo, String descricao, String ncm, double preco, int estoque) {
        this(codigo, descricao, "", "", ncm, "UN", 0, preco, estoque, 1, "");
    }

    // Usado quando a peça vem do cadastro com preço de compra e categoria.
    public Produto(String codigo, String descricao, String marca, String categoria, String ncm,
                   String unidade, double precoCompra, double preco, int estoque, int estoqueMinimo) {
        this(codigo, descricao, marca, categoria, ncm, unidade, precoCompra, preco, estoque, estoqueMinimo, "");
    }

    // Versão com caminho/URL da imagem da peça.
    public Produto(String codigo, String descricao, String marca, String categoria, String ncm,
                   String unidade, double precoCompra, double preco, int estoque, int estoqueMinimo, String imagem) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.marca = marca;
        this.categoria = categoria;
        this.ncm = ncm;
        this.unidade = unidade;
        this.precoCompra = precoCompra;
        this.preco = preco;
        this.estoque = estoque;
        this.estoqueMinimo = estoqueMinimo;
        this.imagem = imagem;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getMarca() {
        return marca;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getNcm() {
        return ncm;
    }

    public String getUnidade() {
        return unidade;
    }

    public double getPrecoCompra() {
        return precoCompra;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    // Chamado depois que a NF-e é emitida.
    public void baixarEstoque(int quantidade) {
        estoque = estoque - quantidade;
    }

    // Formato mostrado na lista de produtos.
    public String toString() {
        String precoFormatado = String.format("R$ %.2f", preco).replace(".", ",");
        return codigo + " - " + descricao + " - NCM " + ncm + " - " + precoFormatado + " - Estoque " + estoque;
    }
}
