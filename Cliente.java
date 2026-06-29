public class Cliente {

    // Dados que aparecem no cadastro e também entram no XML/DANFE.
    // Por enquanto o cliente fica só na lista do programa aberto.

    private String tipoPessoa;
    private String nome;
    private String documento;
    private String inscricaoEstadual;
    private String cep;
    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;
    private String endereco;
    private String telefone;
    private String email;

    // Usado quando a venda precisa montar um cliente rápido com os campos da tela.
    public Cliente(String nome, String documento, String cep, String cidade, String endereco) {
        this("Pessoa Física", nome, documento, "", cep, endereco, "", "", cidade, "", endereco, "", "");
    }

    // Usado na janela de cadastro, onde os dados vêm separados.
    public Cliente(String tipoPessoa, String nome, String documento, String inscricaoEstadual,
                   String cep, String logradouro, String numero, String bairro, String cidade,
                   String uf, String endereco, String telefone, String email) {
        this.tipoPessoa = tipoPessoa;
        this.nome = nome;
        this.documento = documento;
        this.inscricaoEstadual = inscricaoEstadual;
        this.cep = cep;
        this.logradouro = logradouro;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.uf = uf;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public String getTipoPessoa() {
        return tipoPessoa;
    }

    public String getNome() {
        return nome;
    }

    public String getDocumento() {
        return documento;
    }

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    public String getCep() {
        return cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public String getBairro() {
        return bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public String getUf() {
        return uf;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    // Linha mostrada na lista lateral de clientes.
    public String toString() {
        return nome + " - " + documento + " - " + cep + " - " + cidade + "/" + uf + " - " + telefone;
    }
}
