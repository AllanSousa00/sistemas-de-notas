import javafx.application.Application;
import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.geometry.Orientation;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class MainApp extends Application {

    // Paleta usada nos painéis e botões da interface.
    private static final String NAVY = "#1a3055";
    private static final String GREEN = "#2a7a3b";
    private static final String ORANGE = "#c0541a";
    private static final String RED = "#c0392b";
    private static final String GRAY = "#64708a";

    // Locais onde a emissão grava XML, DANFE e imagens das peças.
    private static final String PASTA_XML = "arquivos/xml";
    private static final String PASTA_DANFE = "arquivos/danfe";
    private static final String PASTA_IMAGENS_PRODUTOS = "assets/produtos";
    private static final String ARQUIVO_XML = "nfe.xml";
    private static final String ARQUIVO_DANFE_TXT = "danfe.txt";
    private static final String ARQUIVO_DANFE_PNG = "danfe.png";

    // Listas em memória usadas pelas telas de busca e cadastro.
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Produto> produtos = new ArrayList<>();

    // Cada posição das listas abaixo pertence ao mesmo administrador.
    // Exemplo: adminNomes[0], adminSenhas[0] e adminCargos[0] são da mesma pessoa.
    private ArrayList<String> adminNomes = new ArrayList<>();
    private ArrayList<String> adminSenhas = new ArrayList<>();
    private ArrayList<String> adminCargos = new ArrayList<>();
    private ArrayList<String> adminPessoas = new ArrayList<>();
    private ArrayList<String> adminRecuperacoes = new ArrayList<>();
    private ArrayList<String> adminDocumentos = new ArrayList<>();
    private ArrayList<String> adminTelefones = new ArrayList<>();
    private ArrayList<String> adminEmails = new ArrayList<>();
    private ArrayList<String> adminCeps = new ArrayList<>();
    private ArrayList<String> adminEnderecos = new ArrayList<>();
    private String cargoLogado = "Operador";
    private String palavraRecuperacaoTemp = "";
    private String adminDocumentoTemp = "";
    private String adminTelefoneTemp = "";
    private String adminEmailTemp = "";
    private String adminCepTemp = "";
    private String adminEnderecoTemp = "";

    // Campos reutilizados por busca, venda e emissão da nota.
    private TextField usuario, senha;
    private TextField nome, doc, cep, cidade, endereco, codigo, descricao, ncm, preco, estoque, qtd, desconto, dataCompra;
    private TextField adminPessoa, adminUsuario, adminSenhaNova, adminCargo;
    private ListView<Cliente> listaClientes;
    private ListView<Produto> listaProdutos;
    private ListView<String> listaAdmins;
    private TextArea saida;
    private ImageView imagemDanfe;
    private Label notificacao;
    private Cliente clienteSelecionado;
    private String ultimoXml = "";
    private String ultimoDanfe = "";
    private String ultimaChave = "";
    private String ultimoProtocolo = "";

    public void start(Stage stage) {
        // Contas criadas na abertura para conseguir testar permissões.
        adminNomes.add("admin");
        adminSenhas.add("admin123");
        adminCargos.add("Dono");
        adminPessoas.add("Administrador Principal");
        adminRecuperacoes.add("moto");
        adminDocumentos.add("00000000000");
        adminTelefones.add("(83) 99999-0000");
        adminEmails.add("admin@nfpecas.local");
        adminCeps.add("58225-000");
        adminEnderecos.add("Centro - Solânea/PB");
        adminNomes.add("gerente");
        adminSenhas.add("gerente123");
        adminCargos.add("Gerente");
        adminPessoas.add("Gerente da loja");
        adminRecuperacoes.add("loja");
        adminDocumentos.add("11111111111");
        adminTelefones.add("(83) 98888-0000");
        adminEmails.add("gerente@nfpecas.local");
        adminCeps.add("58225-000");
        adminEnderecos.add("Centro - Solânea/PB");
        adminNomes.add("operador");
        adminSenhas.add("operador123");
        adminCargos.add("Operador");
        adminPessoas.add("Operador do balcão");
        adminRecuperacoes.add("balcao");
        adminDocumentos.add("22222222222");
        adminTelefones.add("(83) 97777-0000");
        adminEmails.add("operador@nfpecas.local");
        adminCeps.add("58225-000");
        adminEnderecos.add("Centro - Solânea/PB");
        carregarDadosIniciais();
        abrirLogin(stage);
    }

    private void abrirLogin(Stage stage) {
        // Primeira janela: valida usuário e libera a tela principal.
        stage.setMaximized(false);
        usuario = campo("admin");
        senha = campo("admin123");
        Label fechar = new Label("●");
        Label meio = new Label("●");
        Label abrir = new Label("●");
        fechar.setStyle("-fx-text-fill: " + RED + ";");
        meio.setStyle("-fx-text-fill: #d4a017;");
        abrir.setStyle("-fx-text-fill: " + GREEN + ";");
        Label barraTexto = new Label("MotoPeças Brasil — Login");
        barraTexto.setStyle("-fx-text-fill: #c8d6ea; -fx-font-size: 12px; -fx-font-weight: bold;");
        HBox barra = new HBox(6, fechar, meio, abrir, barraTexto);
        barra.setStyle("-fx-background-color: " + NAVY + "; -fx-padding: 8 10;");

        Label logo = new Label("🏍️");
        logo.setStyle("-fx-background-color: " + NAVY + "; -fx-text-fill: white; -fx-font-size: 24px; -fx-padding: 8;");
        Label titulo = new Label("MotoPeças Brasil");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");
        Label texto = new Label("");
        texto.setStyle("-fx-text-fill: " + GRAY + ";");
        Button entrar = botao("Entrar", NAVY);
        Button recuperar = botao("Recuperar senha", GRAY);
        Label aviso = new Label("");
        aviso.setStyle("-fx-text-fill: " + RED + ";");
        entrar.setOnAction(e -> {
            if (loginValido(usuario.getText(), senha.getText())) {
                abrirSistema(stage);
            } else {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Usuário ou senha errado.");
            }
        });
        recuperar.setOnAction(e -> abrirRecuperacaoSenha(stage));
        HBox botoesLogin = new HBox(10, entrar, recuperar);
        VBox form = new VBox(8, logo, titulo, texto, rotulo("Usuário"), usuario, rotulo("Senha"), senha, botoesLogin, aviso);
        form.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 24;");
        Label status = new Label(" ");
        status.setStyle("-fx-background-color: #c8ccd8; -fx-text-fill: " + GRAY + "; -fx-font-size: 11px; -fx-padding: 5 10;");
        VBox tela = new VBox(0, barra, form, status);
        stage.setTitle("MotoPeças Brasil - Login");
        stage.setScene(new Scene(tela, 340, 360));
        stage.setMaximized(false);
        stage.setWidth(380);
        stage.setHeight(400);
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.show();
    }

    private void abrirRecuperacaoSenha(Stage dono) {
        // Recuperação local: compara dados do administrador antes de trocar a senha.
        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Recuperar senha");

        TextField campoUsuario = campo("Usuário");
        TextField campoNome = campo("Nome cadastrado");
        TextField campoDocumento = campo("CPF cadastrado");
        TextField campoTelefone = campo("Telefone cadastrado");
        TextField campoCargo = campo("Cargo cadastrado");
        TextField campoPalavra = campo("Palavra de recuperação");
        TextField campoNovaSenha = campo("Nova senha");
        Label aviso = new Label("Use os dados do cadastro para trocar a senha.");
        aviso.setStyle("-fx-text-fill: " + GRAY + ";");

        Button confirmar = botao("Alterar senha", GREEN);

        confirmar.setOnAction(e -> {
            int indice = indiceAdmin(campoUsuario.getText().trim());
            if (indice < 0) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Não achei esse usuário.");
                return;
            }
            boolean nomeConfere = adminPessoas.get(indice).equalsIgnoreCase(campoNome.getText().trim());
            boolean documentoConfere = adminDocumentos.get(indice).equalsIgnoreCase(campoDocumento.getText().trim());
            boolean telefoneConfere = adminTelefones.get(indice).equalsIgnoreCase(campoTelefone.getText().trim());
            boolean cargoConfere = adminCargos.get(indice).equalsIgnoreCase(campoCargo.getText().trim());
            boolean palavraConfere = adminRecuperacoes.get(indice).equalsIgnoreCase(campoPalavra.getText().trim());
            if (!nomeConfere || !documentoConfere || !telefoneConfere || !cargoConfere || !palavraConfere) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Alguma informação não bateu com o cadastro.");
                return;
            }
            if (campoNovaSenha.getText().trim().length() < 4) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Coloque uma senha com pelo menos 4 caracteres.");
                return;
            }
            adminSenhas.set(indice, campoNovaSenha.getText().trim());
            aviso.setStyle("-fx-text-fill: " + GREEN + ";");
            aviso.setText("Senha trocada. Agora volte e entre com ela.");
        });

        VBox form = new VBox(10,
                secao("Recuperar senha"),
                rotulo("Usuário"), campoUsuario,
                rotulo("Nome"), campoNome,
                rotulo("CPF"), campoDocumento,
                rotulo("Telefone"), campoTelefone,
                rotulo("Cargo"), campoCargo,
                rotulo("Recuperação"), campoPalavra,
                rotulo("Nova senha"), campoNovaSenha,
                confirmar,
                aviso);
        form.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 18;");
        janela.setScene(new Scene(form, 400, 560));
        janela.setResizable(false);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private void abrirSistema(Stage stage) {
        // Montagem da tela principal com os cinco blocos do sistema.
        nome = campo("Nome do cliente");
        doc = campo("CPF ou CNPJ");
        cep = campo("CEP");
        cidade = campo("Cidade/UF");
        endereco = campo("Endereço");
        codigo = campo("Código");
        descricao = campo("Peça");
        ncm = campo("NCM");
        preco = campo("Preço");
        estoque = campo("Estoque");
        qtd = campo("Qtd");
        desconto = campo("Desconto");
        dataCompra = campo("Data");
        qtd.setText("1");
        desconto.setText("0");
        dataCompra.setText(LocalDate.now().toString());
        adminPessoa = campo("Nome da pessoa");
        adminUsuario = campo("Usuário");
        adminSenhaNova = campo("Nova senha");
        adminCargo = campo("Dono, Gerente ou Operador");
        cep.setOnKeyReleased(e -> buscarCep());
        cidade.setOnKeyReleased(e -> completarCidade());
        nome.setOnKeyReleased(e -> filtrarClientes());
        doc.setOnKeyReleased(e -> filtrarClientes());
        codigo.setOnKeyReleased(e -> filtrarProdutos());
        descricao.setOnKeyReleased(e -> filtrarProdutos());
        preco.setOnKeyReleased(e -> calcularVendaAutomatico());
        qtd.setOnKeyReleased(e -> calcularVendaAutomatico());
        desconto.setOnKeyReleased(e -> calcularVendaAutomatico());
        dataCompra.setOnKeyReleased(e -> calcularVendaAutomatico());
        adminPessoa.setOnKeyReleased(e -> filtrarAdmins());
        adminUsuario.setOnKeyReleased(e -> filtrarAdmins());

        Button b1 = botao("Novo cliente", ORANGE);
        Button b1a = botao("Ver clientes", NAVY);
        Button b1b = botao("Remover cliente", RED);
        Button b2 = botao("Nova peça", ORANGE);
        Button b2a = botao("Ver produtos", NAVY);
        Button b2b = botao("Remover produto", RED);
        Button b4 = botao("Emitir NF-e", GREEN);
        Button b5 = botao("Limpar", RED);
        Button bAdmin = botao("Criar admin", ORANGE);
        Button bVerAdmin = botao("Ver admins", NAVY);
        Button bVerDanfe = botao("Ver DANFE", NAVY);
        Button bBaixarDanfe = botao("Baixar DANFE", GREEN);
        Button bCompartilhar = botao("Enviar", ORANGE);
        b1.setOnAction(e -> abrirJanelaNovoCliente(stage));
        b1a.setOnAction(e -> abrirJanelaClientes(stage));
        b1b.setOnAction(e -> removerCliente());
        b2.setOnAction(e -> abrirJanelaNovaPeca(stage));
        b2a.setOnAction(e -> abrirJanelaProdutos(stage));
        b2b.setOnAction(e -> removerProduto());
        b4.setOnAction(e -> emitirNota());
        b5.setOnAction(e -> limparTela());
        bAdmin.setOnAction(e -> abrirJanelaCriarAdmin(stage));
        bVerAdmin.setOnAction(e -> abrirJanelaAdmins(stage));
        bVerDanfe.setOnAction(e -> verDanfe());
        bBaixarDanfe.setOnAction(e -> baixarDanfe());
        bCompartilhar.setOnAction(e -> compartilharNota());
        Button b6 = botao("Sair", GRAY);
        b6.setOnAction(e -> abrirLogin(stage));
        Button sairTopo = botao("Sair", GRAY);
        sairTopo.setOnAction(e -> abrirLogin(stage));

        aplicarPermissoes(b1, b1b, b2, b2b, bAdmin, bVerAdmin);

        GridPane clienteGrid = grade();
        add(clienteGrid, "Nome:", nome, 0);
        add(clienteGrid, "CPF/CNPJ:", doc, 1);
        add(clienteGrid, "CEP:", cep, 2);
        add(clienteGrid, "Cidade/UF:", cidade, 3);
        add(clienteGrid, "Endereço:", endereco, 4);
        listaClientes = listaCliente();

        GridPane produtoGrid = grade();
        add(produtoGrid, "Código:", codigo, 0);
        add(produtoGrid, "Descrição:", descricao, 1);
        add(produtoGrid, "NCM:", ncm, 2);
        add(produtoGrid, "Preço (R$):", preco, 3);
        add(produtoGrid, "Estoque:", estoque, 4);
        listaProdutos = listaProduto();

        GridPane vendaGrid = grade();
        add(vendaGrid, "Quantidade:", qtd, 0);
        add(vendaGrid, "Desconto:", desconto, 1);
        add(vendaGrid, "Data compra:", dataCompra, 2);

        listaAdmins = listaAdmin();

        saida = new TextArea();
        saida.setEditable(false);
        saida.setPrefHeight(0);
        saida.setVisible(false);
        saida.setManaged(false);
        saida.setMaxWidth(Double.MAX_VALUE);
        saida.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 12px; -fx-control-inner-background: #fbfcff; -fx-border-color: #aeb8cb;");
        imagemDanfe = new ImageView();
        imagemDanfe.setFitWidth(900);
        imagemDanfe.setPreserveRatio(true);
        imagemDanfe.setStyle("-fx-border-color: #b8bfcf;");

        HBox areaCliente = new HBox(8, clienteGrid, listaClientes);
        HBox areaProduto = new HBox(8, produtoGrid, listaProdutos);
        HBox.setHgrow(listaClientes, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(listaProdutos, javafx.scene.layout.Priority.ALWAYS);
        VBox clienteBox = new VBox(12, areaCliente, new HBox(12, b1, b1a, b1b));
        VBox produtoBox = new VBox(12, areaProduto, new HBox(12, b2, b2a, b2b));
        clienteBox.setStyle("-fx-background-color: white; -fx-padding: 8;");
        produtoBox.setStyle("-fx-background-color: white; -fx-padding: 8;");
        VBox.setVgrow(areaCliente, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(areaProduto, javafx.scene.layout.Priority.ALWAYS);
        VBox painelCliente = painel("Dados do Cliente", clienteBox);
        VBox painelProduto = painel("Dados da Peça", produtoBox);
        VBox adminBox = new VBox(12, listaAdmins, new HBox(12, bAdmin, bVerAdmin));
        adminBox.setStyle("-fx-background-color: white; -fx-padding: 8;");
        VBox.setVgrow(listaAdmins, javafx.scene.layout.Priority.ALWAYS);
        VBox painelAdmin = painel("Administradores", adminBox);
        SplitPane linha1 = new SplitPane(painelCliente, painelProduto, painelAdmin);
        linha1.setDividerPositions(0.33, 0.66);
        linha1.setStyle("-fx-background-color: transparent; -fx-padding: 0;");

        b4.setMaxWidth(Double.MAX_VALUE);
        b5.setMaxWidth(Double.MAX_VALUE);
        b6.setMaxWidth(Double.MAX_VALUE);
        HBox botoesVenda1 = new HBox(b4);
        HBox botoesVenda2 = new HBox(14, b5, b6);
        HBox.setHgrow(b4, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(b5, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(b6, javafx.scene.layout.Priority.ALWAYS);
        VBox botoes = new VBox(14, botoesVenda1, botoesVenda2);
        VBox vendaBox = new VBox(18, vendaGrid, botoes);
        vendaBox.setStyle("-fx-background-color: white; -fx-padding: 12;");
        VBox painelVenda = painel("Venda", vendaBox);
        Label tituloAcoesDanfe = new Label("Ações");
        tituloAcoesDanfe.setStyle("-fx-text-fill: " + NAVY + "; -fx-font-size: 12px; -fx-font-weight: bold;");
        VBox botoesDanfe = new VBox(12, tituloAcoesDanfe, bVerDanfe, bBaixarDanfe, bCompartilhar);
        botoesDanfe.setMinWidth(170);
        botoesDanfe.setPrefWidth(170);
        botoesDanfe.setStyle("-fx-background-color: #f4f6fb; -fx-padding: 14 12; -fx-border-color: #d7deea; -fx-border-width: 0 1 0 0;");
        ScrollPane rolagemDanfe = new ScrollPane(imagemDanfe);
        rolagemDanfe.setFitToWidth(true);
        rolagemDanfe.setPannable(true);
        rolagemDanfe.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rolagemDanfe.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        rolagemDanfe.setStyle("-fx-background: #ffffff; -fx-background-color: #ffffff; -fx-border-color: transparent;");
        rolagemDanfe.viewportBoundsProperty().addListener((obs, antigo, novo) -> imagemDanfe.setFitWidth(Math.max(760, novo.getWidth() - 24)));
        VBox areaImagemDanfe = new VBox(rolagemDanfe);
        areaImagemDanfe.setStyle("-fx-background-color: #ffffff; -fx-padding: 8 12 6 12; -fx-alignment: top-center;");
        HBox.setHgrow(areaImagemDanfe, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(areaImagemDanfe, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(rolagemDanfe, javafx.scene.layout.Priority.ALWAYS);
        HBox danfeCorpo = new HBox(0, botoesDanfe, areaImagemDanfe);
        HBox.setHgrow(danfeCorpo, javafx.scene.layout.Priority.ALWAYS);
        VBox.setVgrow(danfeCorpo, javafx.scene.layout.Priority.ALWAYS);
        VBox resultadoBox = new VBox(0, danfeCorpo);
        resultadoBox.setStyle("-fx-background-color: white;");
        VBox painelResultado = painel("DANFE / Arquivos", resultadoBox);
        painelVenda.setMinWidth(300);
        painelResultado.setMinWidth(620);
        SplitPane linha2 = new SplitPane(painelVenda, painelResultado);
        linha2.setDividerPositions(0.24);
        linha2.setStyle("-fx-background-color: transparent; -fx-padding: 0;");
        VBox.setVgrow(linha2, javafx.scene.layout.Priority.ALWAYS);

        Label fechar = new Label("●");
        Label meio = new Label("●");
        Label abrir = new Label("●");
        fechar.setStyle("-fx-text-fill: " + RED + ";");
        meio.setStyle("-fx-text-fill: #d4a017;");
        abrir.setStyle("-fx-text-fill: " + GREEN + ";");
        Label titulo = new Label("MotoPeças Brasil — Emissão de NF-e | Cargo: " + cargoLogado);
        titulo.setStyle("-fx-text-fill: #c8d6ea; -fx-font-size: 12px; -fx-font-weight: bold;");
        Region espaco = new Region();
        HBox.setHgrow(espaco, javafx.scene.layout.Priority.ALWAYS);
        HBox barra = new HBox(8, fechar, meio, abrir, espaco, titulo, sairTopo);
        barra.setStyle("-fx-background-color: linear-gradient(to right, #10213d, " + NAVY + "); -fx-padding: 8 12;");

        SplitPane corpoDividido = new SplitPane(linha1, linha2);
        corpoDividido.setOrientation(Orientation.VERTICAL);
        corpoDividido.setDividerPositions(0.36);
        corpoDividido.setStyle("-fx-background-color: transparent; -fx-padding: 0;");
        VBox.setVgrow(corpoDividido, javafx.scene.layout.Priority.ALWAYS);

        VBox corpo = new VBox(14, corpoDividido);
        corpo.setStyle("-fx-background-color: linear-gradient(to bottom, #eef1f7, #dde1ea); -fx-padding: 14;");
        VBox.setVgrow(corpo, javafx.scene.layout.Priority.ALWAYS);
        Label status = new Label(" ");
        status.setStyle("-fx-background-color: #c8ccd8; -fx-text-fill: " + GRAY + "; -fx-font-size: 11px; -fx-padding: 6 12;");
        status.setMaxWidth(Double.MAX_VALUE);
        VBox tela = new VBox(0, barra, corpo, status);
        notificacao = new Label("");
        notificacao.setVisible(false);
        notificacao.setWrapText(true);
        notificacao.setMaxWidth(430);
        notificacao.setMouseTransparent(true);
        StackPane telaComAviso = new StackPane(tela, notificacao);
        StackPane.setAlignment(notificacao, Pos.TOP_RIGHT);
        StackPane.setMargin(notificacao, new Insets(102, 22, 0, 0));
        stage.setTitle("MotoPeças Brasil");
        stage.setScene(new Scene(telaComAviso, 1180, 760));
        stage.setResizable(true);
        stage.setMaximized(true);
        stage.show();
        filtrarClientes();
        filtrarProdutos();
        filtrarAdmins();
    }

    private void carregarDadosIniciais() {
        // Clientes e peças iniciais para testar venda sem cadastrar tudo antes.
        if (!clientes.isEmpty() || !produtos.isEmpty()) return;
        clientes.add(new Cliente("Pessoa Física", "João da Silva", "12345678900", "ISENTO",
                "58225-000", "Rua Principal", "100", "Centro", "Solânea", "PB",
                "Rua Principal, 100 - Centro", "(83) 99999-0000", "joao@email.com"));
        clientes.add(new Cliente("Pessoa Jurídica", "Maria Oficina Moto", "11222333000144", "123456789",
                "58000-000", "Av. Epitácio Pessoa", "250", "Centro", "João Pessoa", "PB",
                "Av. Epitácio Pessoa, 250 - Centro", "(83) 98888-0000", "oficina@email.com"));
        produtos.add(new Produto("PAST001", "Pastilha de freio CG 160 Cobreq", "87141000", 79.90, 18));
        produtos.add(new Produto("PAST002", "Pastilha de freio Titan 160 Fischer", "87141000", 89.90, 15));
        produtos.add(new Produto("PAST003", "Pastilha de freio Fazer 250", "87141000", 119.90, 10));
        produtos.add(new Produto("LONA001", "Lona de freio Titan 150/160", "87141000", 69.90, 14));
        produtos.add(new Produto("DISCO001", "Disco de freio Titan/Fan 160", "87141000", 189.90, 8));
        produtos.add(new Produto("OLEO001", "Óleo Motul 5100 10W40 1L", "27101932", 89.90, 30));
        produtos.add(new Produto("OLEO002", "Óleo Mobil Super Moto 20W50 1L", "27101932", 49.90, 25));
        produtos.add(new Produto("OLEO003", "Óleo Yamalube 20W50 1L", "27101932", 59.90, 20));
        produtos.add(new Produto("FILT001", "Filtro de óleo Honda CG 160", "84212300", 44.90, 25));
        produtos.add(new Produto("FILT002", "Filtro de ar Titan/Fan 160", "84213100", 59.90, 18));
        produtos.add(new Produto("FILT003", "Filtro de combustível universal moto", "84212300", 29.90, 30));
        produtos.add(new Produto("RELA001", "Kit relação Titan 160 Riffel com retentor", "87141000", 219.90, 8));
        produtos.add(new Produto("RELA002", "Kit relação Fan 150/160 KMC com retentor", "87141000", 249.90, 7));
        produtos.add(new Produto("CORR001", "Corrente transmissão 428H reforçada", "73158200", 149.90, 12));
        produtos.add(new Produto("PINH001", "Pinhão CG 160 15 dentes", "87141000", 59.90, 15));
        produtos.add(new Produto("COROA001", "Coroa Titan 160 43 dentes", "87141000", 109.90, 10));
        produtos.add(new Produto("VELA001", "Vela NGK CPR8EA-9 CG 160", "85111000", 49.90, 30));
        produtos.add(new Produto("BATER001", "Bateria Moura MA6-D 6Ah", "85071010", 239.90, 6));
        produtos.add(new Produto("BATER002", "Bateria Yuasa YTX7L-BS", "85071010", 429.90, 4));
        produtos.add(new Produto("PNEU001", "Pneu dianteiro 80/100-18 Titan", "40114000", 319.90, 6));
        produtos.add(new Produto("PNEU002", "Pneu traseiro 90/90-18 Titan", "40114000", 429.90, 5));
        produtos.add(new Produto("PNEU003", "Pneu Michelin City Extra 80/100-18", "40114000", 499.90, 4));
        produtos.add(new Produto("CAM001", "Câmara de ar 18 Levorin", "40139000", 64.90, 16));
        produtos.add(new Produto("MAN001", "Manete freio CG 160", "87141000", 49.90, 20));
        produtos.add(new Produto("MAN002", "Manete embreagem CG 160", "87141000", 49.90, 20));
        produtos.add(new Produto("CABO001", "Cabo de embreagem CG 160", "87141000", 69.90, 15));
        produtos.add(new Produto("CABO002", "Cabo acelerador CG 160", "87141000", 79.90, 14));
        produtos.add(new Produto("RETRO001", "Retrovisor par Titan/Fan", "87141000", 89.90, 10));
        produtos.add(new Produto("LAMP001", "Lâmpada farol H4 moto", "85392110", 39.90, 25));
        produtos.add(new Produto("PISC001", "Pisca seta universal par", "85122011", 69.90, 18));
        produtos.add(new Produto("FAROL001", "Bloco óptico farol Titan 160", "85122011", 229.90, 5));
        produtos.add(new Produto("AMORT001", "Amortecedor traseiro CG 160 par", "87141000", 399.90, 4));
        produtos.add(new Produto("GUID001", "Guidão Titan/Fan 160", "87141000", 129.90, 6));
        produtos.add(new Produto("BAU001", "Baú Pro Tork Smart Box 28L", "87141000", 259.90, 5));
        produtos.add(new Produto("CAPA001", "Capa banco CG 160", "87141000", 79.90, 12));
    }

    private GridPane grade() {
        // Grade usada nos formulários de cliente, peça, venda e administrador.
        GridPane grid = new GridPane();
        grid.setHgap(0);
        grid.setVgap(6);
        grid.setStyle("-fx-background-color: white; -fx-padding: 8;");
        return grid;
    }

    private TextField campo(String texto) {
        // Campo de texto com tamanho e borda iguais em todo o sistema.
        TextField t = new TextField();
        t.setPromptText(texto);
        t.setPrefHeight(28);
        t.setPrefWidth(185);
        t.setMaxWidth(Double.MAX_VALUE);
        t.setStyle("-fx-background-color: #fbfcff; -fx-border-color: #aeb8cb; -fx-border-radius: 3; -fx-background-radius: 3; -fx-font-size: 12px; -fx-padding: 4 8;");
        return t;
    }

    private ListView<Cliente> listaCliente() {
        // Lista do bloco "Dados do cliente".
        ListView<Cliente> l = new ListView<>();
        l.setPrefWidth(260);
        l.setPrefHeight(150);
        l.setMaxWidth(Double.MAX_VALUE);
        l.setMaxHeight(Double.MAX_VALUE);
        l.setStyle("-fx-font-size: 12px; -fx-border-color: #aeb8cb; -fx-background-color: #fbfcff;");
        l.setCellFactory(lista -> new javafx.scene.control.ListCell<Cliente>() {
            protected void updateItem(Cliente item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(textoClienteLista(item));
                }
            }
        });
        l.setOnMouseClicked(e -> preencherCliente(l.getSelectionModel().getSelectedItem()));
        return l;
    }

    private ListView<Produto> listaProduto() {
        // Lista do bloco "Dados da peça".
        ListView<Produto> l = new ListView<>();
        l.setPrefWidth(280);
        l.setPrefHeight(150);
        l.setMaxWidth(Double.MAX_VALUE);
        l.setMaxHeight(Double.MAX_VALUE);
        l.setStyle("-fx-font-size: 12px; -fx-border-color: #aeb8cb; -fx-background-color: #fbfcff;");
        l.setOnMouseClicked(e -> preencherProduto(l.getSelectionModel().getSelectedItem()));
        return l;
    }

    private ListView<String> listaAdmin() {
        // Lista do bloco "Administradores".
        ListView<String> l = new ListView<>();
        l.setPrefWidth(260);
        l.setPrefHeight(150);
        l.setMaxWidth(Double.MAX_VALUE);
        l.setMaxHeight(Double.MAX_VALUE);
        l.setStyle("-fx-font-size: 12px; -fx-border-color: #aeb8cb; -fx-background-color: #fbfcff;");
        l.setOnMouseClicked(e -> preencherAdmin(l.getSelectionModel().getSelectedItem()));
        return l;
    }

    private void add(GridPane grid, String label, TextField campo, int linha) {
        grid.add(rotulo(label), 0, linha);
        grid.add(campo, 1, linha);
        GridPane.setHgrow(campo, javafx.scene.layout.Priority.ALWAYS);
    }

    private Label rotulo(String texto) {
        // Rótulo pequeno que fica antes de cada campo.
        Label l = new Label(texto);
        l.setPrefWidth(92);
        l.setStyle("-fx-text-fill: " + NAVY + "; -fx-font-size: 12px; -fx-font-weight: bold;");
        return l;
    }

    private Label secao(String texto) {
        // Tarja azul usada no topo de cada painel.
        Label l = new Label(texto.toUpperCase());
        l.setStyle("-fx-background-color: " + NAVY + "; -fx-text-fill: white; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6 10;");
        return l;
    }

    private VBox painel(String titulo, Node conteudo) {
        // Caixa visual usada para separar cada área da tela.
        VBox p = new VBox(0, secao(titulo), conteudo);
        VBox.setVgrow(conteudo, javafx.scene.layout.Priority.ALWAYS);
        p.setPrefWidth(360);
        p.setMaxWidth(Double.MAX_VALUE);
        p.setStyle("-fx-background-color: white; -fx-border-color: #aeb8cb; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 10, 0.15, 0, 2);");
        return p;
    }

    private Button botao(String texto, String cor) {
        // Botão com cor, tamanho e fonte padronizados.
        Button b = new Button(texto);
        b.setStyle("-fx-background-color: " + cor + "; -fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold; -fx-min-width: 120; -fx-min-height: 34; -fx-background-radius: 4; -fx-cursor: hand;");
        return b;
    }

    private void aplicarPermissoes(Button salvarCliente, Button removerCliente, Button salvarProduto,
                                   Button removerProduto, Button criarAdmin, Button verAdmins) {
        // Habilita ou bloqueia botões conforme o cargo logado.
        boolean dono = cargoLogado.equals("Dono");
        boolean gerente = cargoLogado.equals("Gerente");
        salvarCliente.setDisable(!(dono || gerente));
        removerCliente.setDisable(!dono);
        salvarProduto.setDisable(!(dono || gerente));
        removerProduto.setDisable(!dono);
        criarAdmin.setDisable(!dono);
        verAdmins.setDisable(!dono);
    }

    private boolean loginValido(String user, String pass) {
        // Procura usuário e senha nas listas de administradores.
        for (int i = 0; i < adminNomes.size(); i++) {
            if (adminNomes.get(i).equals(user) && adminSenhas.get(i).equals(pass)) {
                cargoLogado = adminCargos.get(i);
                return true;
            }
        }
        return false;
    }

    private int indiceAdmin(String user) {
        // Localiza a posição do administrador nas listas paralelas.
        for (int i = 0; i < adminNomes.size(); i++) {
            if (adminNomes.get(i).equalsIgnoreCase(user)) {
                return i;
            }
        }
        return -1;
    }

    private boolean podeVerClienteCompleto() {
        return cargoLogado.equals("Dono") || cargoLogado.equals("Gerente");
    }

    private boolean podeVerAdminCompleto() {
        return cargoLogado.equals("Dono");
    }

    private String textoClienteLista(Cliente c) {
        if (podeVerClienteCompleto()) {
            return c.toString();
        }
        return c.getNome() + " - " + mascararDocumento(c.getDocumento()) + " - " + c.getCidade() + "/" + c.getUf();
    }

    private String mascararDocumento(String valor) {
        String limpo = valor == null ? "" : valor.replaceAll("[^0-9]", "");
        if (limpo.length() <= 4) return "***";
        return "***." + limpo.substring(Math.max(0, limpo.length() - 4));
    }

    private String mascararTelefone(String valor) {
        String limpo = valor == null ? "" : valor.replaceAll("[^0-9]", "");
        if (limpo.length() <= 4) return "***";
        return "(**) *****-" + limpo.substring(limpo.length() - 4);
    }

    private String mascararEmail(String valor) {
        if (valor == null || !valor.contains("@")) return "***";
        String[] partes = valor.split("@", 2);
        String inicio = partes[0].isEmpty() ? "*" : partes[0].substring(0, 1);
        return inicio + "***@" + partes[1];
    }

    private String mascararCep(String valor) {
        if (valor == null || valor.length() < 5) return "***";
        return valor.substring(0, 5) + "-***";
    }

    private void filtrarClientes() {
        // Filtra clientes usando nome, documento, telefone, cidade ou e-mail.
        if (listaClientes == null) return;
        String termoNome = nome.getText().toLowerCase().trim();
        String termoDoc = doc.getText().toLowerCase().trim();
        listaClientes.getItems().clear();
        for (Cliente c : clientes) {
            String base = (c.getNome() + " " + c.getDocumento() + " " + c.getCidade() + " " + c.getTelefone() + " " + c.getEmail()).toLowerCase();
            if (termoNome.isEmpty() && termoDoc.isEmpty() || base.contains(termoNome) && base.contains(termoDoc)) {
                listaClientes.getItems().add(c);
            }
            if (c.getNome().equalsIgnoreCase(nome.getText().trim()) || c.getDocumento().equals(doc.getText().trim())) {
                preencherCliente(c);
            }
        }
    }

    private void filtrarProdutos() {
        // Filtra peças usando código, descrição ou NCM.
        if (listaProdutos == null) return;
        String termoCodigo = codigo.getText().toLowerCase().trim();
        String termoDescricao = descricao.getText().toLowerCase().trim();
        listaProdutos.getItems().clear();
        for (Produto p : produtos) {
            String base = (p.getCodigo() + " " + p.getDescricao() + " " + p.getNcm()).toLowerCase();
            if (termoCodigo.isEmpty() && termoDescricao.isEmpty() || base.contains(termoCodigo) && base.contains(termoDescricao)) {
                listaProdutos.getItems().add(p);
            }
            if (p.getCodigo().equalsIgnoreCase(codigo.getText().trim())) {
                preencherProduto(p);
            }
        }
    }

    private void preencherCliente(Cliente c) {
        // Copia o cliente escolhido para os campos usados na emissão.
        if (c == null) return;
        clienteSelecionado = c;
        nome.setText(c.getNome());
        doc.setText(podeVerClienteCompleto() ? c.getDocumento() : mascararDocumento(c.getDocumento()));
        cep.setText(podeVerClienteCompleto() ? c.getCep() : mascararCep(c.getCep()));
        cidade.setText(c.getCidade() + "/" + c.getUf());
        endereco.setText(podeVerClienteCompleto() ? c.getEndereco() : "Endereço protegido");
        saida.setText("Cliente na venda:\n" + c);
    }

    private void preencherProduto(Produto p) {
        // Copia a peça escolhida e atualiza o cálculo da venda.
        if (p == null) return;
        codigo.setText(p.getCodigo());
        descricao.setText(p.getDescricao());
        ncm.setText(p.getNcm());
        preco.setText(String.valueOf(p.getPreco()));
        estoque.setText(String.valueOf(p.getEstoque()));
        saida.setText("Peça na venda:\n" + p);
        calcularVendaAutomatico();
    }

    private void filtrarAdmins() {
        // Preenche a lista de administradores respeitando o cargo logado.
        if (listaAdmins == null) return;
        listaAdmins.getItems().clear();
        if (!podeVerAdminCompleto()) {
            listaAdmins.getItems().add("Administradores: acesso restrito ao Dono");
            return;
        }
        String termo = (adminPessoa.getText() + " " + adminUsuario.getText()).toLowerCase().trim();
        for (int i = 0; i < adminNomes.size(); i++) {
            String admin = adminNomes.get(i);
            String pessoa = adminPessoas.get(i);
            String item = pessoa + " - " + admin + " - " + adminCargos.get(i);
            String base = (pessoa + " " + admin + " " + adminCargos.get(i) + " " +
                    adminDocumentos.get(i) + " " + adminTelefones.get(i) + " " + adminEmails.get(i)).toLowerCase();
            if (termo.isEmpty() || base.contains(termo)) {
                listaAdmins.getItems().add(item);
            }
        }
    }

    private void preencherAdmin(String admin) {
        // Carrega no painel os dados do administrador selecionado.
        if (admin == null) return;
        if (!podeVerAdminCompleto()) {
            saida.setText("Área de administrador: só o Dono vê tudo.");
            avisarErro("Só o Dono vê os administradores.");
            return;
        }
        String[] partes = admin.split(" - ");
        if (partes.length >= 3) {
            adminPessoa.setText(partes[0]);
            adminUsuario.setText(partes[1]);
            adminCargo.setText(partes[2]);
        }
        adminSenhaNova.clear();
        int indice = indiceAdmin(adminUsuario.getText());
        if (indice >= 0) {
            saida.setText("Administrador selecionado:\n" + admin +
                    "\nDocumento: " + adminDocumentos.get(indice) +
                    "\nTelefone: " + adminTelefones.get(indice) +
                    "\nE-mail: " + adminEmails.get(indice) +
                    "\nEndereço: " + adminEnderecos.get(indice));
        } else {
            saida.setText("Administrador selecionado:\n" + admin);
        }
    }

    private void abrirJanelaNovoCliente(Stage dono) {
        // Janela onde entram os dados fiscais e de contato do cliente.
        if (!cargoLogado.equals("Dono") && !cargoLogado.equals("Gerente")) {
            saida.setText("Cliente novo só Dono ou Gerente cadastra.");
            avisarErro("Só Dono ou Gerente cadastra cliente.");
            return;
        }

        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Novo cliente");

        ComboBox<String> tipo = new ComboBox<>();
        tipo.getItems().addAll("Pessoa Física", "Pessoa Jurídica");
        tipo.setValue("Pessoa Física");
        tipo.setPrefWidth(220);

        ComboBox<String> ufCliente = new ComboBox<>();
        ufCliente.getItems().addAll("PB", "PE", "RN", "CE", "AL", "SE", "BA", "MA", "PI", "SP", "RJ", "MG", "ES", "PR", "SC", "RS", "GO", "DF", "MT", "MS", "PA", "AM", "TO", "RO", "AC", "RR", "AP");
        ufCliente.setValue("PB");
        ufCliente.setPrefWidth(220);

        TextField nomeCliente = campo("Nome ou razão social");
        TextField documentoCliente = campo("CPF ou CNPJ");
        TextField ieCliente = campo("Inscrição estadual ou ISENTO");
        TextField cepCliente = campo("CEP");
        TextField logradouroCliente = campo("Logradouro");
        TextField numeroCliente = campo("Número");
        TextField bairroCliente = campo("Bairro");
        TextField cidadeCliente = campo("Cidade");
        TextField telefoneCliente = campo("Telefone");
        TextField emailCliente = campo("E-mail");
        Label aviso = new Label("CEP preenchido completa endereço, bairro, cidade e UF.");
        aviso.setStyle("-fx-text-fill: " + GRAY + ";");

        cepCliente.setOnKeyReleased(e -> buscarCepCadastro(cepCliente, logradouroCliente, bairroCliente, cidadeCliente, ufCliente, aviso));
        cidadeCliente.setOnKeyReleased(e -> completarCidadeCadastro(cepCliente, cidadeCliente, logradouroCliente, bairroCliente, ufCliente));
        tipo.setOnAction(e -> {
            if (tipo.getValue().equals("Pessoa Física")) {
                documentoCliente.setPromptText("CPF");
                ieCliente.setText("ISENTO");
            } else {
                documentoCliente.setPromptText("CNPJ");
                ieCliente.clear();
            }
        });
        ieCliente.setText("ISENTO");

        Button salvar = botao("Salvar cliente", ORANGE);
        salvar.setOnAction(e -> {
            if (nomeCliente.getText().trim().isEmpty() || documentoCliente.getText().trim().isEmpty() || telefoneCliente.getText().trim().isEmpty()) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Faltou nome, documento ou telefone.");
                return;
            }
            String enderecoCompleto = logradouroCliente.getText().trim() + ", " + numeroCliente.getText().trim() + " - " + bairroCliente.getText().trim();
            Cliente cliente = new Cliente(
                    tipo.getValue(),
                    nomeCliente.getText().trim(),
                    documentoCliente.getText().trim(),
                    ieCliente.getText().trim(),
                    cepCliente.getText().trim(),
                    logradouroCliente.getText().trim(),
                    numeroCliente.getText().trim(),
                    bairroCliente.getText().trim(),
                    cidadeCliente.getText().trim(),
                    ufCliente.getValue(),
                    enderecoCompleto,
                    telefoneCliente.getText().trim(),
                    emailCliente.getText().trim()
            );
            clientes.add(cliente);
            preencherCliente(cliente);
            filtrarClientes();
            aviso.setStyle("-fx-text-fill: " + GREEN + ";");
                aviso.setText("Cliente salvo.");
        });

        GridPane grid = grade();
        grid.add(rotulo("Tipo:"), 0, 0);
        grid.add(tipo, 1, 0);
        add(grid, "Nome:", nomeCliente, 1);
        add(grid, "CPF/CNPJ:", documentoCliente, 2);
        add(grid, "IE:", ieCliente, 3);
        add(grid, "CEP:", cepCliente, 4);
        add(grid, "Logradouro:", logradouroCliente, 5);
        add(grid, "Número:", numeroCliente, 6);
        add(grid, "Bairro:", bairroCliente, 7);
        add(grid, "Cidade:", cidadeCliente, 8);
        grid.add(rotulo("UF:"), 0, 9);
        grid.add(ufCliente, 1, 9);
        add(grid, "Telefone:", telefoneCliente, 10);
        add(grid, "E-mail:", emailCliente, 11);

        VBox form = new VBox(12, secao("Novo cliente"), grid, salvar, aviso);
        form.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 18;");
        janela.setScene(new Scene(form, 430, 650));
        janela.setResizable(false);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private void listarClientes() {
        if (clientes.isEmpty()) {
            saida.setText("Ainda não tem cliente cadastrado.");
            return;
        }
        String texto = "CLIENTES CADASTRADOS\n\n";
        for (int i = 0; i < clientes.size(); i++) {
            texto += (i + 1) + ". " + clientes.get(i) + "\n";
        }
        saida.setText(texto);
    }

    private void abrirJanelaClientes(Stage dono) {
        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Clientes cadastrados");

        ListView<Cliente> lista = new ListView<>();
        lista.getItems().addAll(clientes);
        lista.setPrefWidth(360);
        lista.setMaxHeight(Double.MAX_VALUE);
        lista.setCellFactory(lv -> new javafx.scene.control.ListCell<Cliente>() {
            protected void updateItem(Cliente item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : textoClienteLista(item));
            }
        });

        Label titulo = new Label("Clientes");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");

        Label dados = new Label("");
        dados.setWrapText(true);
        dados.setStyle("-fx-font-size: 13px; -fx-text-fill: #10213d;");

        Button usarNaVenda = botao("Selecionar", GREEN);
        usarNaVenda.setOnAction(e -> {
            Cliente escolhido = lista.getSelectionModel().getSelectedItem();
            if (escolhido != null) {
                preencherCliente(escolhido);
                janela.close();
            }
        });

        lista.getSelectionModel().selectedItemProperty().addListener((obs, antigo, cliente) -> {
            if (cliente == null) return;
            titulo.setText(cliente.getNome());
            dados.setText(montarDadosCliente(cliente));
        });

        if (!clientes.isEmpty()) {
            lista.getSelectionModel().select(0);
        }

        VBox detalheBox = new VBox(14, secao("Dados do cliente"), titulo, dados, usarNaVenda);
        detalheBox.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 16;");
        HBox.setHgrow(detalheBox, javafx.scene.layout.Priority.ALWAYS);

        HBox corpo = new HBox(14, lista, detalheBox);
        corpo.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 14;");
        janela.setScene(new Scene(corpo, 860, 480));
        janela.setResizable(true);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private String montarDadosCliente(Cliente c) {
        // Texto do detalhe do cliente, com máscara quando o cargo não pode ver tudo.
        if (!podeVerClienteCompleto()) {
            return "Tipo: " + c.getTipoPessoa() +
                    "\nNome/Razão social: " + c.getNome() +
                    "\nCPF/CNPJ: " + mascararDocumento(c.getDocumento()) +
                    "\nCEP: " + mascararCep(c.getCep()) +
                    "\nCidade: " + c.getCidade() +
                    "\nUF: " + c.getUf() +
                    "\nEndereço: protegido" +
                    "\nTelefone: " + mascararTelefone(c.getTelefone()) +
                    "\nE-mail: " + mascararEmail(c.getEmail()) +
                    "\n\nDados completos liberados apenas para Dono ou Gerente.";
        }
        return "Tipo: " + c.getTipoPessoa() +
                "\nNome/Razão social: " + c.getNome() +
                "\nCPF/CNPJ: " + c.getDocumento() +
                "\nInscrição estadual: " + valorOuTraco(c.getInscricaoEstadual()) +
                "\nCEP: " + c.getCep() +
                "\nLogradouro: " + valorOuTraco(c.getLogradouro()) +
                "\nNúmero: " + valorOuTraco(c.getNumero()) +
                "\nBairro: " + valorOuTraco(c.getBairro()) +
                "\nCidade: " + c.getCidade() +
                "\nUF: " + c.getUf() +
                "\nEndereço completo: " + c.getEndereco() +
                "\nTelefone: " + valorOuTraco(c.getTelefone()) +
                "\nE-mail: " + valorOuTraco(c.getEmail());
    }

    private void removerCliente() {
        // Remove o cliente mais recente da lista em memória.
        if (clientes.isEmpty()) {
            saida.setText("Não tem cliente para remover.");
            avisarAtencao("Não tem cliente para remover.");
            return;
        }
        Cliente removido = clientes.remove(clientes.size() - 1);
        saida.setText("Cliente removido:\n" + removido);
        avisarOk("Cliente removido.");
        filtrarClientes();
    }

    private void abrirJanelaNovaPeca(Stage dono) {
        // Janela de nova peça com código calculado pela categoria.
        if (!cargoLogado.equals("Dono") && !cargoLogado.equals("Gerente")) {
            saida.setText("Peça nova só Dono ou Gerente cadastra.");
            avisarErro("Só Dono ou Gerente cadastra peça.");
            return;
        }

        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Nova peça");

        TextField codigoPeca = campo("Automático");
        codigoPeca.setEditable(false);
        TextField descricaoPeca = campo("Nome da peça");
        TextField marcaPeca = campo("Marca");
        ComboBox<String> categoriaPeca = new ComboBox<>();
        categoriaPeca.getItems().addAll(
                "Freio",
                "Pastilha de freio",
                "Lona de freio",
                "Disco de freio",
                "Fluido de freio",
                "Óleo",
                "Filtro",
                "Filtro de óleo",
                "Filtro de ar",
                "Filtro de combustível",
                "Transmissão",
                "Relação",
                "Corrente",
                "Coroa",
                "Pinhão",
                "Elétrica",
                "Bateria",
                "Estator",
                "Regulador retificador",
                "Relé",
                "Chicote",
                "Pneu",
                "Câmara de ar",
                "Roda",
                "Raio",
                "Cubo",
                "Motor",
                "Pistão",
                "Anel",
                "Cilindro",
                "Biela",
                "Virabrequim",
                "Cabeçote",
                "Válvula",
                "Comando",
                "Embreagem",
                "Ignição",
                "Vela",
                "Cachimbo de vela",
                "Bobina",
                "CDI",
                "Injeção",
                "Bico injetor",
                "Bomba de combustível",
                "Sensor",
                "Carburador",
                "Suspensão",
                "Amortecedor",
                "Bengala",
                "Mesa",
                "Direção",
                "Rolamento",
                "Retentor",
                "Junta",
                "Parafuso",
                "Porca",
                "Arruela",
                "Cabo",
                "Cabo de embreagem",
                "Cabo acelerador",
                "Cabo de freio",
                "Manete",
                "Pedal",
                "Guidão",
                "Manopla",
                "Retrovisor",
                "Iluminação",
                "Farol",
                "Lanterna",
                "Lâmpada",
                "Pisca",
                "Buzina",
                "Escapamento",
                "Ponteira",
                "Curva de escape",
                "Carenagem",
                "Paralama",
                "Rabeta",
                "Tampa lateral",
                "Banco",
                "Capa de banco",
                "Tanque",
                "Tampa de tanque",
                "Baú",
                "Suporte",
                "Bagageiro",
                "Protetor de motor",
                "Protetor de mão",
                "Ferramenta",
                "Capacete",
                "Luva",
                "Jaqueta",
                "Bota",
                "Capa de capacete",
                "Capa de chuva",
                "Acessório",
                "Limpeza",
                "Lubrificante",
                "Graxa",
                "Spray",
                "Adesivo",
                "Trava",
                "Alarme",
                "Carregador USB",
                "Suporte de celular"
        );
        categoriaPeca.setValue("Freio");
        categoriaPeca.setPrefWidth(185);
        TextField ncmPeca = campo("NCM");
        ComboBox<String> unidadePeca = new ComboBox<>();
        unidadePeca.getItems().addAll(
                "UN",
                "PC",
                "PÇ",
                "JG",
                "PAR",
                "KIT",
                "CX",
                "PCT",
                "BD",
                "LT",
                "ML",
                "L",
                "GL",
                "KG",
                "G",
                "M",
                "CM",
                "MM",
                "RL",
                "DZ",
                "CENTO",
                "MIL",
                "SERV",
                "H",
                "DIÁRIA"
        );
        unidadePeca.setValue("UN");
        unidadePeca.setPrefWidth(185);
        TextField compraPeca = campo("Preço de compra");
        TextField vendaPeca = campo("Preço de venda");
        TextField estoquePeca = campo("Estoque atual");
        TextField estoqueMinimoPeca = campo("Estoque mínimo");
        TextField imagemPeca = campo("Imagem");
        Label aviso = new Label("Categoria define código, NCM e unidade.");
        aviso.setStyle("-fx-text-fill: " + GRAY + ";");
        Button salvar = botao("Salvar peça", ORANGE);
        Button escolherImagem = botao("Escolher imagem", NAVY);

        escolherImagem.setOnAction(e -> {
            FileChooser seletor = new FileChooser();
            seletor.setTitle("Escolher imagem da peça");
            seletor.getExtensionFilters().add(new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg", "*.webp"));
            File arquivo = seletor.showOpenDialog(janela);
            if (arquivo != null) {
                imagemPeca.setText(arquivo.getAbsolutePath());
            }
        });

        categoriaPeca.setOnAction(e -> sugerirDadosPeca(categoriaPeca.getValue(), codigoPeca, ncmPeca, unidadePeca, aviso));
        sugerirDadosPeca(categoriaPeca.getValue(), codigoPeca, ncmPeca, unidadePeca, aviso);

        salvar.setOnAction(e -> {
            if (descricaoPeca.getText().trim().isEmpty() || ncmPeca.getText().trim().isEmpty()
                    || vendaPeca.getText().trim().isEmpty() || estoquePeca.getText().trim().isEmpty()) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Faltou descrição, NCM, preço de venda ou estoque.");
                return;
            }
            try {
                Produto produto = new Produto(
                        codigoPeca.getText().trim(),
                        descricaoPeca.getText().trim(),
                        marcaPeca.getText().trim(),
                        categoriaPeca.getValue(),
                        ncmPeca.getText().trim(),
                        unidadePeca.getValue(),
                        compraPeca.getText().trim().isEmpty() ? 0 : Double.parseDouble(compraPeca.getText().replace(",", ".")),
                        Double.parseDouble(vendaPeca.getText().replace(",", ".")),
                        Integer.parseInt(estoquePeca.getText().trim()),
                        estoqueMinimoPeca.getText().trim().isEmpty() ? 1 : Integer.parseInt(estoqueMinimoPeca.getText().trim()),
                        imagemPeca.getText().trim()
                );
                produtos.add(produto);
                preencherProduto(produto);
                filtrarProdutos();
                aviso.setStyle("-fx-text-fill: " + GREEN + ";");
                aviso.setText("Peça salva.");
                abrirJanelaProdutos(janela, produto);
            } catch (Exception ex) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Confira preço e estoque.");
            }
        });

        GridPane dadosGrid = grade();
        add(dadosGrid, "Código:", codigoPeca, 0);
        add(dadosGrid, "Descrição:", descricaoPeca, 1);
        add(dadosGrid, "Marca:", marcaPeca, 2);
        dadosGrid.add(rotulo("Categoria:"), 0, 3);
        dadosGrid.add(categoriaPeca, 1, 3);
        add(dadosGrid, "NCM:", ncmPeca, 4);
        dadosGrid.add(rotulo("Unidade:"), 0, 5);
        dadosGrid.add(unidadePeca, 1, 5);

        GridPane valoresGrid = grade();
        add(valoresGrid, "Compra:", compraPeca, 0);
        add(valoresGrid, "Venda:", vendaPeca, 1);
        add(valoresGrid, "Estoque:", estoquePeca, 2);
        add(valoresGrid, "Mínimo:", estoqueMinimoPeca, 3);
        add(valoresGrid, "Imagem:", imagemPeca, 4);

        VBox dadosBox = new VBox(8, secao("Dados da peça"), dadosGrid);
        VBox valoresBox = new VBox(8, secao("Preço, estoque e imagem"), valoresGrid, escolherImagem);
        dadosBox.setPrefWidth(360);
        valoresBox.setPrefWidth(300);
        dadosBox.setMaxWidth(Double.MAX_VALUE);
        valoresBox.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(dadosBox, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(valoresBox, javafx.scene.layout.Priority.ALWAYS);
        HBox colunas = new HBox(16, dadosBox, valoresBox);
        colunas.setStyle("-fx-alignment: top-center;");
        aviso.setMaxWidth(Double.MAX_VALUE);
        HBox rodape = new HBox(14, salvar, aviso);
        HBox.setHgrow(aviso, javafx.scene.layout.Priority.ALWAYS);
        rodape.setStyle("-fx-alignment: center-left;");

        VBox form = new VBox(14, secao("Nova peça"), colunas, rodape);
        form.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 18;");
        janela.setScene(new Scene(form, 760, 430));
        janela.setResizable(true);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private void listarProdutos() {
        if (produtos.isEmpty()) {
            saida.setText("Ainda não tem peça cadastrada.");
            return;
        }
        String texto = "PEÇAS CADASTRADAS\n\n";
        for (int i = 0; i < produtos.size(); i++) {
            texto += (i + 1) + ". " + produtos.get(i) + "\n";
        }
        saida.setText(texto);
    }

    private void abrirJanelaProdutos(Stage dono) {
        abrirJanelaProdutos(dono, null);
    }

    private void abrirJanelaProdutos(Stage dono, Produto produtoInicial) {
        // Consulta de produtos com galeria de imagens por código.
        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Produtos cadastrados");

        ListView<Produto> lista = new ListView<>();
        lista.getItems().addAll(produtos);
        lista.setPrefWidth(340);
        lista.setMaxHeight(Double.MAX_VALUE);

        ImageView foto = new ImageView();
        foto.setFitWidth(360);
        foto.setFitHeight(230);
        foto.setPreserveRatio(true);

        Label titulo = new Label("Peças");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");
        Label especificacoes = new Label("");
        especificacoes.setWrapText(true);
        especificacoes.setStyle("-fx-text-fill: #10213d; -fx-font-size: 12px;");
        Label fonteImagem = new Label("");
        fonteImagem.setWrapText(true);
        fonteImagem.setStyle("-fx-text-fill: " + GRAY + "; -fx-font-size: 11px;");
        final int[] fotoAtual = {0};

        Button usarNaVenda = botao("Selecionar", GREEN);
        Button fotoAnterior = botao("◀ Foto", NAVY);
        Button proximaFoto = botao("Foto ▶", NAVY);
        usarNaVenda.setOnAction(e -> {
            Produto escolhido = lista.getSelectionModel().getSelectedItem();
            if (escolhido != null) {
                preencherProduto(escolhido);
                janela.close();
            }
        });
        fotoAnterior.setOnAction(e -> {
            Produto escolhido = lista.getSelectionModel().getSelectedItem();
            if (escolhido == null) return;
            int totalFotos = totalFotosProduto(escolhido);
            fotoAtual[0] = fotoAtual[0] <= 0 ? Math.max(totalFotos - 1, 0) : fotoAtual[0] - 1;
            carregarFotoProduto(escolhido, foto, fonteImagem, fotoAtual[0]);
        });
        proximaFoto.setOnAction(e -> {
            Produto escolhido = lista.getSelectionModel().getSelectedItem();
            if (escolhido == null) return;
            int totalFotos = totalFotosProduto(escolhido);
            fotoAtual[0] = totalFotos <= 1 ? 0 : (fotoAtual[0] + 1) % totalFotos;
            carregarFotoProduto(escolhido, foto, fonteImagem, fotoAtual[0]);
        });

        lista.getSelectionModel().selectedItemProperty().addListener((obs, antigo, produto) -> {
            if (produto == null) return;
            fotoAtual[0] = 0;
            titulo.setText(produto.getDescricao());
            especificacoes.setText(montarEspecificacoesProduto(produto));
            carregarFotoProduto(produto, foto, fonteImagem, fotoAtual[0]);
        });
        if (produtoInicial != null) {
            lista.getSelectionModel().select(produtoInicial);
        } else if (!produtos.isEmpty()) {
            lista.getSelectionModel().select(0);
        }

        HBox navegacaoFotos = new HBox(10, fotoAnterior, proximaFoto);
        navegacaoFotos.setStyle("-fx-alignment: center;");
        VBox fotoBox = new VBox(10, foto, navegacaoFotos, fonteImagem);
        fotoBox.setStyle("-fx-background-color: white; -fx-padding: 12; -fx-border-color: #aeb8cb;");
        VBox detalheBox = new VBox(12, secao("Detalhes da peça"), titulo, fotoBox, especificacoes, usarNaVenda);
        detalheBox.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 14;");
        HBox.setHgrow(detalheBox, javafx.scene.layout.Priority.ALWAYS);

        HBox corpo = new HBox(14, lista, detalheBox);
        corpo.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 14;");
        janela.setScene(new Scene(corpo, 880, 520));
        janela.setResizable(true);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private String montarEspecificacoesProduto(Produto p) {
        // Dados exibidos na janela "Produtos cadastrados".
        return "Código: " + p.getCodigo() +
                "\nMarca: " + valorOuTraco(p.getMarca()) +
                "\nCategoria: " + valorOuTraco(p.getCategoria()) +
                "\nNCM: " + p.getNcm() +
                "\nUnidade: " + valorOuTraco(p.getUnidade()) +
                "\nPreço de compra: R$ " + moeda(p.getPrecoCompra()) +
                "\nPreço de venda: R$ " + moeda(p.getPreco()) +
                "\nEstoque atual: " + p.getEstoque() +
                "\nEstoque mínimo: " + p.getEstoqueMinimo() +
                "\nImagem: " + (p.getImagem() == null || p.getImagem().trim().isEmpty() ? "não cadastrada" : "cadastrada");
    }

    private String valorOuTraco(String texto) {
        if (texto == null || texto.trim().isEmpty()) return "-";
        return texto;
    }

    private void carregarFotoProduto(Produto p, ImageView foto, Label fonteImagem, int angulo) {
        // Prioridade da imagem: pasta assets/produtos, depois caminho informado no cadastro.
        try {
            ArrayList<File> imagensLocais = listarImagensProduto(p.getCodigo());
            if (!imagensLocais.isEmpty()) {
                int indice = angulo;
                if (indice < 0) indice = 0;
                if (indice >= imagensLocais.size()) indice = indice % imagensLocais.size();
                File imagemLocal = imagensLocais.get(indice);
                foto.setImage(new Image(imagemLocal.toURI().toString()));
                fonteImagem.setText((indice + 1) + "/" + imagensLocais.size() + " · " + imagemLocal.getName());
                return;
            }

            String origemManual = p.getImagem() == null ? "" : p.getImagem().trim();
            if (!origemManual.isEmpty()) {
                Image imagem;
                if (origemManual.startsWith("http://") || origemManual.startsWith("https://")) {
                    imagem = new Image(origemManual, true);
                } else {
                    imagem = new Image(new File(origemManual).toURI().toString());
                }
                foto.setImage(imagem);
                fonteImagem.setText("Imagem do cadastro");
                return;
            }

            foto.setImage(null);
            fonteImagem.setText("Sem foto cadastrada");
        } catch (Exception e) {
            foto.setImage(null);
            fonteImagem.setText("Foto não abriu");
        }
    }

    private int totalFotosProduto(Produto produto) {
        return listarImagensProduto(produto.getCodigo()).size();
    }

    private ArrayList<File> listarImagensProduto(String codigoProduto) {
        // Agrupa fotos pelo prefixo do produto, como PAST001_0.jpg.
        ArrayList<File> imagens = new ArrayList<>();
        File pasta = new File(PASTA_IMAGENS_PRODUTOS);
        if (!pasta.exists()) return imagens;

        File[] arquivos = pasta.listFiles();
        if (arquivos == null) return imagens;

        String prefixo = codigoProduto + "_";
        for (File arquivo : arquivos) {
            String nome = arquivo.getName().toLowerCase();
            if (!arquivo.isFile()) continue;
            if (!nome.startsWith(prefixo.toLowerCase())) continue;
            if (nome.endsWith(".jpg") || nome.endsWith(".jpeg") || nome.endsWith(".png")) {
                imagens.add(arquivo);
            }
        }

        imagens.sort((a, b) -> Integer.compare(indiceImagem(a.getName()), indiceImagem(b.getName())));
        return imagens;
    }

    private int indiceImagem(String nomeArquivo) {
        int sublinhado = nomeArquivo.lastIndexOf('_');
        int ponto = nomeArquivo.lastIndexOf('.');
        if (sublinhado < 0 || ponto <= sublinhado) return 0;
        try {
            return Integer.parseInt(nomeArquivo.substring(sublinhado + 1, ponto));
        } catch (Exception e) {
            return 0;
        }
    }

    private void sugerirDadosPeca(String categoriaSelecionada, TextField campoCodigo,
                                  TextField campoNcm, ComboBox<String> campoUnidade, Label aviso) {
        // Preenche código, NCM e unidade a partir da categoria escolhida.
        String prefixo = "PEC";
        String ncmSugerido = "87141000";
        String unidade = "UN";

        if (categoriaSelecionada.equals("Freio") || categoriaSelecionada.equals("Pastilha de freio") || categoriaSelecionada.equals("Lona de freio") || categoriaSelecionada.equals("Disco de freio") || categoriaSelecionada.equals("Fluido de freio")) { prefixo = "FRE"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Óleo") || categoriaSelecionada.equals("Lubrificante") || categoriaSelecionada.equals("Graxa") || categoriaSelecionada.equals("Spray")) { prefixo = "OLE"; ncmSugerido = "27101932"; unidade = "LT"; }
        else if (categoriaSelecionada.equals("Filtro") || categoriaSelecionada.equals("Filtro de óleo") || categoriaSelecionada.equals("Filtro de ar") || categoriaSelecionada.equals("Filtro de combustível")) { prefixo = "FIL"; ncmSugerido = "84212300"; }
        else if (categoriaSelecionada.equals("Transmissão") || categoriaSelecionada.equals("Relação") || categoriaSelecionada.equals("Corrente") || categoriaSelecionada.equals("Coroa") || categoriaSelecionada.equals("Pinhão")) { prefixo = "TRA"; ncmSugerido = "87141000"; unidade = "KIT"; }
        else if (categoriaSelecionada.equals("Elétrica") || categoriaSelecionada.equals("Estator") || categoriaSelecionada.equals("Regulador retificador") || categoriaSelecionada.equals("Relé") || categoriaSelecionada.equals("Chicote") || categoriaSelecionada.equals("Alarme") || categoriaSelecionada.equals("Carregador USB")) { prefixo = "ELE"; ncmSugerido = "85122011"; }
        else if (categoriaSelecionada.equals("Bateria")) { prefixo = "BAT"; ncmSugerido = "85071010"; }
        else if (categoriaSelecionada.equals("Pneu")) { prefixo = "PNE"; ncmSugerido = "40114000"; }
        else if (categoriaSelecionada.equals("Câmara de ar")) { prefixo = "CAM"; ncmSugerido = "40139000"; }
        else if (categoriaSelecionada.equals("Roda") || categoriaSelecionada.equals("Raio") || categoriaSelecionada.equals("Cubo")) { prefixo = "ROD"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Motor") || categoriaSelecionada.equals("Pistão") || categoriaSelecionada.equals("Anel") || categoriaSelecionada.equals("Cilindro") || categoriaSelecionada.equals("Biela") || categoriaSelecionada.equals("Virabrequim") || categoriaSelecionada.equals("Cabeçote") || categoriaSelecionada.equals("Válvula") || categoriaSelecionada.equals("Comando") || categoriaSelecionada.equals("Embreagem")) { prefixo = "MOT"; ncmSugerido = "84099190"; }
        else if (categoriaSelecionada.equals("Ignição") || categoriaSelecionada.equals("Vela") || categoriaSelecionada.equals("Cachimbo de vela") || categoriaSelecionada.equals("Bobina") || categoriaSelecionada.equals("CDI")) { prefixo = "IGN"; ncmSugerido = "85111000"; }
        else if (categoriaSelecionada.equals("Injeção") || categoriaSelecionada.equals("Bico injetor") || categoriaSelecionada.equals("Bomba de combustível") || categoriaSelecionada.equals("Sensor")) { prefixo = "INJ"; ncmSugerido = "84099190"; }
        else if (categoriaSelecionada.equals("Carburador")) { prefixo = "CAR"; ncmSugerido = "84099190"; }
        else if (categoriaSelecionada.equals("Suspensão") || categoriaSelecionada.equals("Amortecedor") || categoriaSelecionada.equals("Bengala") || categoriaSelecionada.equals("Mesa")) { prefixo = "SUS"; ncmSugerido = "87141000"; unidade = "PAR"; }
        else if (categoriaSelecionada.equals("Direção")) { prefixo = "DIR"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Rolamento")) { prefixo = "ROL"; ncmSugerido = "84821010"; }
        else if (categoriaSelecionada.equals("Retentor")) { prefixo = "RET"; ncmSugerido = "40169300"; }
        else if (categoriaSelecionada.equals("Junta")) { prefixo = "JUN"; ncmSugerido = "84841000"; unidade = "JG"; }
        else if (categoriaSelecionada.equals("Parafuso") || categoriaSelecionada.equals("Porca") || categoriaSelecionada.equals("Arruela")) { prefixo = "FIX"; ncmSugerido = "73181500"; }
        else if (categoriaSelecionada.equals("Cabo") || categoriaSelecionada.equals("Cabo de embreagem") || categoriaSelecionada.equals("Cabo acelerador") || categoriaSelecionada.equals("Cabo de freio")) { prefixo = "CAB"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Manete")) { prefixo = "MAN"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Pedal")) { prefixo = "PED"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Guidão") || categoriaSelecionada.equals("Manopla")) { prefixo = "GUI"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Retrovisor")) { prefixo = "ESP"; ncmSugerido = "70091000"; unidade = "PAR"; }
        else if (categoriaSelecionada.equals("Iluminação") || categoriaSelecionada.equals("Farol") || categoriaSelecionada.equals("Lanterna") || categoriaSelecionada.equals("Lâmpada")) { prefixo = "ILU"; ncmSugerido = "85122011"; }
        else if (categoriaSelecionada.equals("Pisca")) { prefixo = "PIS"; ncmSugerido = "85122011"; unidade = "PAR"; }
        else if (categoriaSelecionada.equals("Buzina")) { prefixo = "BUZ"; ncmSugerido = "85123000"; }
        else if (categoriaSelecionada.equals("Escapamento") || categoriaSelecionada.equals("Ponteira") || categoriaSelecionada.equals("Curva de escape")) { prefixo = "ESC"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Carenagem") || categoriaSelecionada.equals("Paralama") || categoriaSelecionada.equals("Rabeta") || categoriaSelecionada.equals("Tampa lateral")) { prefixo = "CAR"; ncmSugerido = "39269090"; }
        else if (categoriaSelecionada.equals("Banco") || categoriaSelecionada.equals("Capa de banco")) { prefixo = "BAN"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Tanque") || categoriaSelecionada.equals("Tampa de tanque")) { prefixo = "TAN"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Baú")) { prefixo = "BAU"; ncmSugerido = "42021220"; }
        else if (categoriaSelecionada.equals("Suporte") || categoriaSelecionada.equals("Bagageiro") || categoriaSelecionada.equals("Protetor de motor") || categoriaSelecionada.equals("Protetor de mão") || categoriaSelecionada.equals("Suporte de celular")) { prefixo = "SUP"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Ferramenta")) { prefixo = "FER"; ncmSugerido = "82055900"; }
        else if (categoriaSelecionada.equals("Capacete")) { prefixo = "CAP"; ncmSugerido = "65061000"; }
        else if (categoriaSelecionada.equals("Luva")) { prefixo = "LUV"; ncmSugerido = "42032900"; unidade = "PAR"; }
        else if (categoriaSelecionada.equals("Jaqueta") || categoriaSelecionada.equals("Bota") || categoriaSelecionada.equals("Capa de capacete") || categoriaSelecionada.equals("Capa de chuva")) { prefixo = "VES"; ncmSugerido = "62014000"; }
        else if (categoriaSelecionada.equals("Acessório")) { prefixo = "ACE"; ncmSugerido = "87141000"; }
        else if (categoriaSelecionada.equals("Limpeza")) { prefixo = "LIM"; ncmSugerido = "34029039"; }
        else if (categoriaSelecionada.equals("Adesivo")) { prefixo = "ADE"; ncmSugerido = "39199090"; }
        else if (categoriaSelecionada.equals("Trava")) { prefixo = "TRA"; ncmSugerido = "83014000"; }

        campoCodigo.setText(prefixo + String.format("%03d", produtos.size() + 1));
        campoNcm.setText(ncmSugerido);
        campoUnidade.setValue(unidade);
        aviso.setStyle("-fx-text-fill: " + GRAY + ";");
        aviso.setText("Conferir antes de salvar.");
    }

    private void removerProduto() {
        // Remove a peça mais recente da lista em memória.
        if (produtos.isEmpty()) {
            saida.setText("Não tem peça para remover.");
            avisarAtencao("Não tem peça para remover.");
            return;
        }
        Produto removido = produtos.remove(produtos.size() - 1);
        saida.setText("Peça removida:\n" + removido);
        avisarOk("Peça removida.");
        filtrarProdutos();
    }

    private void atualizarEstoqueProdutoSalvo(String codigoProduto, int novoEstoque) {
        // Mantém a lista de produtos com o estoque que ficou após a emissão.
        for (Produto produto : produtos) {
            if (produto.getCodigo().equals(codigoProduto)) {
                produto.setEstoque(novoEstoque);
            }
        }
        filtrarProdutos();
    }

    private void criarAdmin() {
        // Grava um novo administrador nas listas de usuários.
        if (!cargoLogado.equals("Dono")) {
            saida.setText("Só o Dono pode criar administrador.");
            avisarErro("Só o Dono cria administrador.");
            return;
        }
        String pessoa = adminPessoa.getText().trim();
        String user = adminUsuario.getText().trim();
        String pass = adminSenhaNova.getText().trim();
        String cargo = adminCargo.getText().trim();
        String recuperacao = palavraRecuperacaoTemp.trim();
        String documentoAdmin = adminDocumentoTemp.trim();
        String telefoneAdmin = adminTelefoneTemp.trim();
        String emailAdmin = adminEmailTemp.trim();
        String cepAdmin = adminCepTemp.trim();
        String enderecoAdmin = adminEnderecoTemp.trim();
        if (pessoa.isEmpty() || user.isEmpty() || pass.isEmpty() || cargo.isEmpty() || recuperacao.isEmpty()
                || documentoAdmin.isEmpty() || telefoneAdmin.isEmpty() || emailAdmin.isEmpty()) {
            saida.setText("Complete o cadastro do administrador.");
            avisarAtencao("Complete os dados do administrador.");
            return;
        }
        if (!cargo.equals("Dono") && !cargo.equals("Gerente") && !cargo.equals("Operador")) {
            saida.setText("Cargo aceito: Dono, Gerente ou Operador.");
            avisarAtencao("Use Dono, Gerente ou Operador.");
            return;
        }
        for (String nomeAdmin : adminNomes) {
            if (nomeAdmin.equals(user)) {
                saida.setText("Esse usuário de administrador já existe.");
                avisarAtencao("Esse usuário já existe.");
                return;
            }
        }
        adminPessoas.add(pessoa);
        adminNomes.add(user);
        adminSenhas.add(pass);
        adminCargos.add(cargo);
        adminRecuperacoes.add(recuperacao);
        adminDocumentos.add(documentoAdmin);
        adminTelefones.add(telefoneAdmin);
        adminEmails.add(emailAdmin);
        adminCeps.add(cepAdmin);
        adminEnderecos.add(enderecoAdmin);
        palavraRecuperacaoTemp = "";
        adminDocumentoTemp = "";
        adminTelefoneTemp = "";
        adminEmailTemp = "";
        adminCepTemp = "";
        adminEnderecoTemp = "";
        saida.setText("Administrador salvo: " + pessoa + " - " + cargo);
        avisarOk("Administrador salvo.");
        filtrarAdmins();
    }

    private void abrirJanelaCriarAdmin(Stage dono) {
        // Cadastro de administrador com dados pessoais, cargo e recuperação.
        if (!cargoLogado.equals("Dono")) {
            saida.setText("Só o Dono pode criar administrador.");
            avisarErro("Só o Dono cria administrador.");
            return;
        }
        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Novo administrador");

        TextField pessoa = campo("Nome da pessoa");
        TextField documento = campo("CPF");
        TextField telefone = campo("Telefone");
        TextField email = campo("E-mail");
        TextField cepAdmin = campo("CEP");
        TextField enderecoAdmin = campo("Endereço");
        TextField cidadeAdmin = campo("Cidade/UF");
        TextField user = campo("Usuário");
        TextField pass = campo("Senha inicial");
        ComboBox<String> cargo = new ComboBox<>();
        cargo.getItems().addAll("Dono", "Gerente", "Operador");
        cargo.setValue("Operador");
        cargo.setPrefWidth(185);
        TextField recuperacao = campo("Palavra de recuperação");
        Label aviso = new Label("Dados pessoais, acesso e recuperação.");
        aviso.setStyle("-fx-text-fill: " + GRAY + ";");
        Button salvar = botao("Salvar administrador", ORANGE);

        final String[] ultimoCepAdminConsultado = {""};
        cepAdmin.textProperty().addListener((obs, antigo, novo) -> {
            String numero = novo.replaceAll("\\D", "");
            if (numero.length() < 8) {
                ultimoCepAdminConsultado[0] = "";
                return;
            }
            if (numero.length() == 8 && !numero.equals(ultimoCepAdminConsultado[0])) {
                ultimoCepAdminConsultado[0] = numero;
                buscarCepAdmin(cepAdmin, enderecoAdmin, cidadeAdmin, aviso);
            }
        });
        cepAdmin.setOnAction(e -> buscarCepAdmin(cepAdmin, enderecoAdmin, cidadeAdmin, aviso));
        cidadeAdmin.setOnKeyReleased(e -> completarCidadeAdmin(cepAdmin, enderecoAdmin, cidadeAdmin));

        salvar.setOnAction(e -> {
            adminPessoa.setText(pessoa.getText());
            adminUsuario.setText(user.getText());
            adminSenhaNova.setText(pass.getText());
            adminCargo.setText(cargo.getValue());
            palavraRecuperacaoTemp = recuperacao.getText();
            adminDocumentoTemp = documento.getText();
            adminTelefoneTemp = telefone.getText();
            adminEmailTemp = email.getText();
            adminCepTemp = cepAdmin.getText();
            adminEnderecoTemp = enderecoAdmin.getText() + " - " + cidadeAdmin.getText();
            criarAdmin();
            if (saida.getText().startsWith("Administrador salvo:")) {
                aviso.setStyle("-fx-text-fill: " + GREEN + ";");
                aviso.setText("Administrador salvo.");
            } else {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText(saida.getText());
            }
        });

        GridPane dadosGrid = grade();
        add(dadosGrid, "Nome:", pessoa, 0);
        add(dadosGrid, "CPF:", documento, 1);
        add(dadosGrid, "Telefone:", telefone, 2);
        add(dadosGrid, "E-mail:", email, 3);
        add(dadosGrid, "CEP:", cepAdmin, 4);
        add(dadosGrid, "Endereço:", enderecoAdmin, 5);
        add(dadosGrid, "Cidade/UF:", cidadeAdmin, 6);

        GridPane acessoGrid = grade();
        add(acessoGrid, "Usuário:", user, 0);
        add(acessoGrid, "Senha:", pass, 1);
        acessoGrid.add(rotulo("Cargo:"), 0, 2);
        acessoGrid.add(cargo, 1, 2);
        add(acessoGrid, "Recuperação:", recuperacao, 3);

        VBox dadosBox = new VBox(8, secao("Dados da pessoa"), dadosGrid);
        VBox acessoBox = new VBox(8, secao("Acesso ao sistema"), acessoGrid);
        dadosBox.setPrefWidth(440);
        acessoBox.setPrefWidth(360);
        dadosBox.setMaxWidth(Double.MAX_VALUE);
        acessoBox.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(dadosBox, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(acessoBox, javafx.scene.layout.Priority.ALWAYS);
        HBox colunas = new HBox(16, dadosBox, acessoBox);
        colunas.setStyle("-fx-alignment: top-center;");
        HBox.setHgrow(colunas, javafx.scene.layout.Priority.ALWAYS);

        aviso.setMaxWidth(Double.MAX_VALUE);
        HBox rodape = new HBox(14, salvar, aviso);
        HBox.setHgrow(aviso, javafx.scene.layout.Priority.ALWAYS);
        rodape.setStyle("-fx-alignment: center-left;");

        VBox form = new VBox(14, secao("Novo administrador"), colunas, rodape);
        form.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 18;");
        janela.setScene(new Scene(form, 760, 410));
        janela.setResizable(true);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private void abrirJanelaAdmins(Stage dono) {
        // Consulta de administradores liberada apenas para o cargo Dono.
        if (!cargoLogado.equals("Dono")) {
            saida.setText("Área de administrador: só o Dono vê tudo.");
            avisarErro("Só o Dono vê os administradores.");
            return;
        }

        Stage janela = new Stage();
        janela.initOwner(dono);
        janela.initModality(Modality.APPLICATION_MODAL);
        janela.setTitle("Administradores");

        TextField busca = campo("Buscar administrador");
        ListView<String> lista = new ListView<>();
        lista.setPrefWidth(320);
        lista.setMaxHeight(Double.MAX_VALUE);
        lista.setStyle("-fx-font-size: 12px; -fx-border-color: #aeb8cb; -fx-background-color: #fbfcff;");

        TextArea detalhes = new TextArea();
        detalhes.setEditable(false);
        detalhes.setWrapText(true);
        detalhes.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 12px; -fx-control-inner-background: #fbfcff; -fx-border-color: #aeb8cb;");
        detalhes.setText("");

        Runnable carregarLista = () -> {
            String termo = busca.getText().toLowerCase().trim();
            lista.getItems().clear();
            for (int i = 0; i < adminNomes.size(); i++) {
                String item = adminPessoas.get(i) + " - " + adminNomes.get(i) + " - " + adminCargos.get(i);
                String base = (item + " " + adminDocumentos.get(i) + " " + adminTelefones.get(i) + " " + adminEmails.get(i)).toLowerCase();
                if (termo.isEmpty() || base.contains(termo)) {
                    lista.getItems().add(item);
                }
            }
        };

        busca.setOnKeyReleased(e -> carregarLista.run());
        lista.setOnMouseClicked(e -> {
            String item = lista.getSelectionModel().getSelectedItem();
            if (item == null) return;
            String[] partes = item.split(" - ");
            if (partes.length < 2) return;
            int indice = indiceAdmin(partes[1]);
            if (indice < 0) return;
            detalhes.setText(
                    "Nome: " + adminPessoas.get(indice) +
                    "\nUsuário: " + adminNomes.get(indice) +
                    "\nCargo: " + adminCargos.get(indice) +
                    "\nCPF: " + adminDocumentos.get(indice) +
                    "\nTelefone: " + adminTelefones.get(indice) +
                    "\nE-mail: " + adminEmails.get(indice) +
                    "\nCEP: " + adminCeps.get(indice) +
                    "\nEndereço: " + adminEnderecos.get(indice)
            );
        });

        Button fechar = botao("Fechar", GRAY);
        fechar.setOnAction(e -> janela.close());

        VBox ladoLista = new VBox(10, secao("Administradores"), busca, lista);
        ladoLista.setStyle("-fx-background-color: white; -fx-padding: 12;");
        VBox.setVgrow(lista, javafx.scene.layout.Priority.ALWAYS);

        VBox ladoDetalhes = new VBox(10, secao("Dados"), detalhes, fechar);
        ladoDetalhes.setStyle("-fx-background-color: white; -fx-padding: 12;");
        VBox.setVgrow(detalhes, javafx.scene.layout.Priority.ALWAYS);

        HBox corpo = new HBox(14, ladoLista, ladoDetalhes);
        HBox.setHgrow(ladoDetalhes, javafx.scene.layout.Priority.ALWAYS);
        corpo.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 14;");

        carregarLista.run();
        if (!lista.getItems().isEmpty()) {
            lista.getSelectionModel().select(0);
            String primeiro = lista.getItems().get(0);
            String[] partes = primeiro.split(" - ");
            if (partes.length >= 2) {
                int indice = indiceAdmin(partes[1]);
                if (indice >= 0) {
                    detalhes.setText(
                            "Nome: " + adminPessoas.get(indice) +
                            "\nUsuário: " + adminNomes.get(indice) +
                            "\nCargo: " + adminCargos.get(indice) +
                            "\nCPF: " + adminDocumentos.get(indice) +
                            "\nTelefone: " + adminTelefones.get(indice) +
                            "\nE-mail: " + adminEmails.get(indice) +
                            "\nCEP: " + adminCeps.get(indice) +
                            "\nEndereço: " + adminEnderecos.get(indice)
                    );
                }
            }
        }

        janela.setScene(new Scene(corpo, 820, 480));
        janela.setResizable(true);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private void calcularVendaAutomatico() {
        // Atualiza subtotal, ICMS e total quando quantidade, preço ou desconto mudam.
        if (saida == null) return;
        if (vazio(codigo) || vazio(descricao) || vazio(preco) || vazio(qtd)) return;
        try {
            Produto p = new Produto(codigo.getText(), descricao.getText(), ncm.getText(), valor(preco), vazio(estoque) ? 0 : inteiro(estoque));
            int quantidade = inteiro(qtd);
            double desc = vazio(desconto) ? 0 : valor(desconto);
            double subtotal = p.getPreco() * quantidade;
            double aliquota = aliquotaIcmsPorData();
            double icms = subtotal * aliquota;
            double total = subtotal + icms - desc;
            saida.setText("Venda calculada automaticamente\n\nPeça: " + p.getDescricao() +
                    "\nQuantidade: " + quantidade +
                    "\nSubtotal: R$ " + moeda(subtotal) +
                    "\nICMS " + percentual(aliquota) + ": R$ " + moeda(icms) +
                    "\nDesconto: R$ " + moeda(desc) +
                    "\nTotal da nota: R$ " + moeda(total));
        } catch (Exception ignored) {
        }
    }

    private void emitirNota() {
        // Ponto final da venda: valida dados, gera arquivos e reduz o estoque.
        if (vazio(nome) || vazio(doc) || vazio(cidade) || vazio(endereco) ||
                vazio(codigo) || vazio(descricao) || vazio(ncm) || vazio(preco) || vazio(estoque)) {
            saida.setText("Falta cliente ou peça.");
            if (vazio(nome) || vazio(doc) || vazio(cidade) || vazio(endereco)) {
                avisarAtencao("Falta escolher ou preencher o cliente.");
            } else {
                avisarAtencao("Falta escolher ou preencher a peça.");
            }
            return;
        }
        try {
            Cliente c = clienteSelecionado != null && clienteSelecionado.getNome().equals(nome.getText())
                    ? clienteSelecionado
                    : new Cliente(nome.getText(), doc.getText(), cep.getText(), cidade.getText(), endereco.getText());
            Produto p = new Produto(codigo.getText(), descricao.getText(), ncm.getText(), valor(preco), inteiro(estoque));
            int quantidade = inteiro(qtd);
            if (quantidade > p.getEstoque()) {
                saida.setText("Sem estoque suficiente. Saldo atual: " + p.getEstoque());
                avisarErro("Sem estoque suficiente. Saldo: " + p.getEstoque() + ".");
                return;
            }
            double desc = vazio(desconto) ? 0 : valor(desconto);
            double total = p.getPreco() * quantidade;
            double icms = total * aliquotaIcmsPorData();
            ultimaChave = gerarChaveAcesso();
            ultimoProtocolo = "135260000000001";
            String xml = montarXml(c, p, quantidade, total, icms, desc, ultimaChave, ultimoProtocolo);
            String danfe = montarDanfe(c, p, quantidade, total, icms, desc, ultimaChave, ultimoProtocolo);
            FileWriter arquivo = new FileWriter(arquivoXml());
            arquivo.write(xml);
            arquivo.close();
            FileWriter danfeTxt = new FileWriter(arquivoDanfe(ARQUIVO_DANFE_TXT));
            danfeTxt.write(danfe);
            danfeTxt.close();
            gerarImagemDanfe(danfe);
            ultimoXml = xml;
            ultimoDanfe = danfe;
            p.baixarEstoque(quantidade);
            estoque.setText(String.valueOf(p.getEstoque()));
            atualizarEstoqueProdutoSalvo(p.getCodigo(), p.getEstoque());
            imagemDanfe.setImage(new Image(arquivoDanfe(ARQUIVO_DANFE_PNG).toURI().toString()));
            saida.setText("NF-e emitida.");
            avisarOk("NF-e emitida.");
        } catch (Exception e) {
            saida.setText("Revise cliente, peça e quantidade.");
            avisarErro("Revise cliente, peça e quantidade.");
        }
    }

    private String montarXml(Cliente c, Produto p, int quantidade, double total, double icms, double desc, String chave, String protocolo) {
        // Monta a estrutura XML usada pelo arquivo arquivos/xml/nfe.xml.
        return "<nfeProc versao=\"4.00\">\n" +
                "  <NFe>\n" +
                "    <infNFe Id=\"NFe" + chave + "\">\n" +
                "      <ide><natOp>Venda de mercadoria</natOp><mod>55</mod><serie>1</serie><nNF>1</nNF></ide>\n" +
                "      <emit><CNPJ>99999999000199</CNPJ><xNome>MotoPeças Brasil LTDA</xNome></emit>\n" +
                "      <dest><xNome>" + c.getNome() + "</xNome><documento>" + c.getDocumento() + "</documento></dest>\n" +
                "      <det nItem=\"1\"><prod><cProd>" + p.getCodigo() + "</cProd><xProd>" + p.getDescricao() +
                "</xProd><NCM>" + p.getNcm() + "</NCM><qCom>" + quantidade + "</qCom><vUnCom>" + numero(p.getPreco()) +
                "</vUnCom></prod></det>\n" +
                "      <total><vProd>" + numero(total) + "</vProd><vICMS>" + numero(icms) + "</vICMS><vDesc>" + numero(desc) +
                "</vDesc><vNF>" + numero(total + icms - desc) + "</vNF></total>\n" +
                "    </infNFe>\n" +
                "  </NFe>\n" +
                "  <protNFe><infProt><chNFe>" + chave + "</chNFe><nProt>" + protocolo + "</nProt></infProt></protNFe>\n" +
                "</nfeProc>";
    }

    private String montarDanfe(Cliente c, Produto p, int quantidade, double total, double icms, double desc, String chave, String protocolo) {
        // Texto intermediário lido pelo desenho do DANFE.
        String documentoTela = podeVerClienteCompleto() ? c.getDocumento() : mascararDocumento(c.getDocumento());
        String enderecoTela = podeVerClienteCompleto() ? c.getEndereco() : "Endereço protegido";
        String cepTela = podeVerClienteCompleto() ? c.getCep() : mascararCep(c.getCep());
        return "============================================================\n" +
                "DANFE - DOCUMENTO AUXILIAR DA NOTA FISCAL ELETRÔNICA\n" +
                "============================================================\n\n" +
                "[IDENTIFICAÇÃO DA NOTA]\n" +
                "NF-e Nº 000001 | Série 1 | Protocolo " + protocolo + "\n" +
                "Chave de acesso: " + chave + "\n" +
                "Natureza da operação: Venda de mercadoria\n" +
                "Data da operação: " + dataCompra.getText() + "\n\n" +
                "[EMITENTE]\n" +
                "Emitente: MotoPeças Brasil LTDA | CNPJ 99.999.999/0001-99 | IE 123456789\n" +
                "Endereço do emitente: Rua Principal, 100 - Centro - Solânea/PB | CEP 58225-000\n\n" +
                "[DESTINATÁRIO]\n" +
                "Destinatário: " + c.getNome() + " | Documento " + documentoTela + "\n" +
                "Endereço: " + enderecoTela + " - " + c.getCidade() + " | CEP " + cepTela + "\n\n" +
                "[PRODUTO]\n" +
                "Produto: " + p.getCodigo() + " - " + p.getDescricao() + " | NCM " + p.getNcm() + "\n" +
                "Quantidade: " + quantidade + " | Valor unitário R$ " + moeda(p.getPreco()) + "\n\n" +
                "[CÁLCULO DO IMPOSTO]\n" +
                "Alíquota ICMS: " + percentual(aliquotaIcmsPorData()) + "\n" +
                "Produtos R$ " + moeda(total) + " | ICMS R$ " + moeda(icms) + " | Desconto R$ " + moeda(desc) + " | Total R$ " + moeda(total + icms - desc) + "\n\n" +
                "============================================================\n" +
                "Texto para conferência. O DANFE visual está em danfe.png.\n" +
                "============================================================";
    }

    private void gerarImagemDanfe(String texto) throws Exception {
        // Desenha o layout do DANFE no arquivo arquivos/danfe/danfe.png.
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(1240, 1754, java.awt.image.BufferedImage.TYPE_INT_RGB);
        java.awt.Graphics2D g = img.createGraphics();
        g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(0, 0, 1240, 1754);
        g.setColor(java.awt.Color.BLACK);

        String produto = linha(texto, "Produto:");
        String produtoSemTitulo = produto.replace("Produto: ", "");
        String prodCodigo = antes(produtoSemTitulo, " - ");
        String produtoResto = depois(produtoSemTitulo, " - ");
        String prodDescricao = antes(produtoResto, " | NCM ");
        String prodNcm = depois(produtoResto, " | NCM ");
        String linhaQtd = linha(texto, "Quantidade:");
        String qtdDanfe = entre(linhaQtd, "Quantidade: ", " |");
        String unitarioDanfe = depois(linhaQtd, "Valor unitário R$ ");
        String linhaTotais = linha(texto, "Produtos R$");
        String totalProdutoDanfe = entre(linhaTotais, "Produtos R$ ", " |");

        String valorProdutos = entre(linhaTotais, "Produtos R$ ", " |");
        String valorIcms = entre(linhaTotais, "ICMS R$ ", " |");
        String valorDesconto = entre(linhaTotais, "Desconto R$ ", " |");
        String valorNota = depois(linhaTotais, "Total R$ ");
        String aliquotaIcms = depois(linha(texto, "Alíquota ICMS:"), "Alíquota ICMS: ");

        int x = 40;
        int y = 38;
        int w = 1160;

        g.setStroke(new java.awt.BasicStroke(1.3f));
        campoDanfe(g, "RECEBEMOS DE LOJA MOTO PEÇAS LTDA OS PRODUTOS CONSTANTES DA NOTA FISCAL INDICADA ABAIXO", x, y, 740, 64);
        campoDanfe(g, "DATA DE RECEBIMENTO", x + 740, y, 190, 64);
        campoDanfe(g, "ASSINATURA DO RECEBEDOR", x + 930, y, 230, 64);
        campoDanfe(g, "NF-e", x + 930, y + 64, 230, 58);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
        g.drawString("Nº 000001", x + 960, y + 95);
        g.drawString("SÉRIE 1", x + 960, y + 116);

        y += 145;
        g.drawRect(x, y, w, 245);

        g.drawRect(x, y, 355, 245);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
        g.drawString("MotoPeças Brasil LTDA", x + 18, y + 38);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        g.drawString("CNPJ: 99.999.999/0001-99", x + 18, y + 72);
        g.drawString("IE: 123456789", x + 18, y + 98);
        g.drawString("Rua Principal, 100 - Centro", x + 18, y + 124);
        g.drawString("Solânea/PB - CEP 58225-000", x + 18, y + 150);
        g.drawString("Telefone: (83) 0000-0000", x + 18, y + 176);

        g.drawRect(x + 355, y, 250, 245);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 34));
        g.drawString("DANFE", x + 420, y + 48);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 14));
        g.drawString("Documento Auxiliar da", x + 420, y + 80);
        g.drawString("Nota Fiscal Eletrônica", x + 420, y + 100);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 16));
        g.drawString("0 - ENTRADA", x + 425, y + 142);
        g.drawString("1 - SAÍDA", x + 425, y + 166);
        g.drawRect(x + 545, y + 124, 38, 48);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 28));
        g.drawString("1", x + 556, y + 158);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 17));
        g.drawString("Nº 000001", x + 425, y + 205);
        g.drawString("SÉRIE 1", x + 425, y + 228);

        g.drawRect(x + 605, y, 555, 245);
        desenharCodigoBarras(g, x + 655, y + 24);
        g.setFont(new java.awt.Font("Consolas", java.awt.Font.BOLD, 15));
        g.drawString(formatarChave(ultimaChave), x + 630, y + 116);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
        g.drawString("Consulta de autenticidade no portal nacional da NF-e", x + 725, y + 142);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 11));
        g.drawString("CHAVE DE ACESSO", x + 620, y + 174);
        g.setFont(new java.awt.Font("Consolas", java.awt.Font.PLAIN, 12));
        g.drawString(formatarChave(ultimaChave), x + 620, y + 200);

        y += 262;
        campoDanfe(g, "NATUREZA DA OPERAÇÃO", x, y, 430, 58);
        campoDanfe(g, "PROTOCOLO DE AUTORIZAÇÃO DE USO", x + 430, y, 370, 58);
        campoDanfe(g, "INSCRIÇÃO ESTADUAL", x + 800, y, 180, 58);
        campoDanfe(g, "CNPJ", x + 980, y, 180, 58);
        valorCampoDanfe(g, "Venda de mercadoria", x + 12, y + 40);
        valorCampoDanfe(g, ultimoProtocolo, x + 442, y + 40);
        valorCampoDanfe(g, "123456789", x + 812, y + 40);
        valorCampoDanfe(g, "99.999.999/0001-99", x + 992, y + 40);

        y += 86;
        tituloBlocoDanfe(g, "DESTINATÁRIO / REMETENTE", x, y, w);
        y += 28;
        campoDanfe(g, "NOME / RAZÃO SOCIAL", x, y, 560, 58);
        campoDanfe(g, "CPF / CNPJ", x + 560, y, 260, 58);
        campoDanfe(g, "DATA DA EMISSÃO", x + 820, y, 170, 58);
        campoDanfe(g, "DATA DE SAÍDA", x + 990, y, 170, 58);
        String destinatario = linha(texto, "Destinatário:").replace("Destinatário: ", "");
        valorCampoDanfe(g, cortar(antes(destinatario, " | Documento "), 58), x + 12, y + 40);
        valorCampoDanfe(g, depois(destinatario, "Documento "), x + 572, y + 40);
        String dataOperacao = depois(linha(texto, "Data da operação:"), "Data da operação: ");
        valorCampoDanfe(g, dataOperacao, x + 832, y + 40);
        valorCampoDanfe(g, dataOperacao, x + 1002, y + 40);
        y += 58;
        campoDanfe(g, "ENDEREÇO", x, y, 520, 58);
        campoDanfe(g, "MUNICÍPIO / UF", x + 520, y, 300, 58);
        campoDanfe(g, "CEP", x + 820, y, 170, 58);
        campoDanfe(g, "FONE / FAX", x + 990, y, 170, 58);
        String endereco = linha(texto, "Endereço:").replace("Endereço: ", "");
        valorCampoDanfe(g, cortar(antes(endereco, " - "), 52), x + 12, y + 40);
        String cidade = entre(endereco, " - ", " | CEP ");
        valorCampoDanfe(g, cidade, x + 532, y + 40);
        valorCampoDanfe(g, depois(endereco, "CEP "), x + 832, y + 40);
        valorCampoDanfe(g, "", x + 1002, y + 40);

        y += 86;
        tituloBlocoDanfe(g, "CÁLCULO DO IMPOSTO", x, y, w);
        y += 28;
        int col = w / 5;
        campoDanfe(g, "BASE DE CÁLCULO DO ICMS", x, y, col, 64);
        campoDanfe(g, "VALOR DO ICMS", x + col, y, col, 64);
        campoDanfe(g, "VALOR TOTAL DOS PRODUTOS", x + col * 2, y, col, 64);
        campoDanfe(g, "VALOR DO DESCONTO", x + col * 3, y, col, 64);
        campoDanfe(g, "VALOR TOTAL DA NOTA", x + col * 4, y, w - col * 4, 64);
        valorCampoDanfe(g, "R$ " + valorProdutos, x + 12, y + 43);
        valorCampoDanfe(g, "R$ " + valorIcms, x + col + 12, y + 43);
        valorCampoDanfe(g, "R$ " + valorProdutos, x + col * 2 + 12, y + 43);
        valorCampoDanfe(g, "R$ " + valorDesconto, x + col * 3 + 12, y + 43);
        g.setColor(new java.awt.Color(42, 122, 59));
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
        g.drawString("R$ " + valorNota, x + col * 4 + 12, y + 46);
        g.setColor(java.awt.Color.BLACK);

        y += 92;
        tituloBlocoDanfe(g, "DADOS DOS PRODUTOS / SERVIÇOS", x, y, w);
        y += 28;
        g.drawRect(x, y, w, 210);
        int[] xs = {x, x + 90, x + 545, x + 660, x + 725, x + 805, x + 870, x + 955, x + 1065, x + w};
        for (int xi : xs) g.drawLine(xi, y, xi, y + 210);
        g.drawLine(x, y + 36, x + w, y + 36);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 10));
        g.drawString("CÓDIGO", x + 10, y + 23);
        g.drawString("DESCRIÇÃO DO PRODUTO / SERVIÇO", x + 100, y + 23);
        g.drawString("NCM/SH", x + 555, y + 23);
        g.drawString("CST", x + 670, y + 23);
        g.drawString("CFOP", x + 735, y + 23);
        g.drawString("UN", x + 815, y + 23);
        g.drawString("QTD", x + 880, y + 23);
        g.drawString("VL. UNIT.", x + 965, y + 23);
        g.drawString("VL. TOTAL", x + 1075, y + 23);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 13));
        g.drawString(prodCodigo, x + 10, y + 72);
        g.drawString(cortar(prodDescricao, 58), x + 100, y + 72);
        g.drawString(prodNcm, x + 555, y + 72);
        g.drawString("00", x + 670, y + 72);
        g.drawString("5102", x + 735, y + 72);
        g.drawString("UN", x + 815, y + 72);
        g.drawString(qtdDanfe, x + 880, y + 72);
        g.drawString("R$ " + unitarioDanfe, x + 965, y + 72);
        g.drawString("R$ " + totalProdutoDanfe, x + 1075, y + 72);

        y += 240;
        tituloBlocoDanfe(g, "TRANSPORTADOR / VOLUMES TRANSPORTADOS", x, y, w);
        y += 28;
        campoDanfe(g, "RAZÃO SOCIAL", x, y, 430, 58);
        campoDanfe(g, "FRETE POR CONTA", x + 430, y, 180, 58);
        campoDanfe(g, "PLACA DO VEÍCULO", x + 610, y, 190, 58);
        campoDanfe(g, "UF", x + 800, y, 80, 58);
        campoDanfe(g, "CNPJ / CPF", x + 880, y, 280, 58);
        valorCampoDanfe(g, "Sem transporte informado", x + 12, y + 40);
        valorCampoDanfe(g, "9 - Sem frete", x + 442, y + 40);

        y += 92;
        tituloBlocoDanfe(g, "DADOS ADICIONAIS", x, y, w);
        y += 28;
        g.drawRect(x, y, w, 175);
        g.drawLine(x + 770, y, x + 770, y + 175);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 11));
        g.drawString("INFORMAÇÕES COMPLEMENTARES", x + 12, y + 22);
        g.drawString("RESERVADO AO FISCO", x + 782, y + 22);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 13));
        g.drawString("Emissão local para estudo. Esta nota não foi enviada à SEFAZ.", x + 12, y + 55);
        g.drawString("ICMS aplicado: " + aliquotaIcms + ". Valores calculados conforme cadastro do produto.", x + 12, y + 80);
        g.drawString("Chave de acesso: " + formatarChave(ultimaChave), x + 12, y + 105);

        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 10));
        g.drawString("MotoPeças Brasil - DANFE gerado no balcão", x, 1715);
        g.drawString("Página 1 de 1", 1125, 1715);
        g.dispose();
        javax.imageio.ImageIO.write(img, "png", arquivoDanfe(ARQUIVO_DANFE_PNG));
    }

    private File pastaXml() {
        // Cria arquivos/xml quando ainda não existe.
        File pasta = new File(PASTA_XML);
        if (!pasta.exists()) pasta.mkdirs();
        return pasta;
    }

    private File pastaDanfe() {
        // Cria arquivos/danfe quando ainda não existe.
        File pasta = new File(PASTA_DANFE);
        if (!pasta.exists()) pasta.mkdirs();
        return pasta;
    }

    private File arquivoXml() {
        return new File(pastaXml(), ARQUIVO_XML);
    }

    private File arquivoDanfe(String nomeArquivo) {
        return new File(pastaDanfe(), nomeArquivo);
    }

    private String caminhoXml() {
        return arquivoXml().getPath();
    }

    private String caminhoDanfe(String nomeArquivo) {
        return arquivoDanfe(nomeArquivo).getPath();
    }

    private void tituloBlocoDanfe(java.awt.Graphics2D g, String titulo, int x, int y, int w) {
        g.setColor(new java.awt.Color(225, 229, 236));
        g.fillRect(x, y, w, 28);
        g.setColor(java.awt.Color.BLACK);
        g.drawRect(x, y, w, 28);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 12));
        g.drawString(titulo, x + 8, y + 19);
    }

    private void campoDanfe(java.awt.Graphics2D g, String titulo, int x, int y, int w, int h) {
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(x, y, w, h);
        g.setColor(java.awt.Color.BLACK);
        g.drawRect(x, y, w, h);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 10));
        g.drawString(titulo, x + 7, y + 16);
    }

    private void valorCampoDanfe(java.awt.Graphics2D g, String valor, int x, int y) {
        g.setColor(java.awt.Color.BLACK);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 13));
        g.drawString(valor, x, y);
    }

    private void desenharCodigoBarras(java.awt.Graphics2D g, int x, int y) {
        // Barras desenhadas para o cabeçalho do DANFE.
        g.setColor(java.awt.Color.BLACK);
        for (int i = 0; i < 210; i += 5) {
            int altura = 38 + (i % 15);
            int largura = (i % 3) + 1;
            g.fillRect(x + i, y, largura, altura);
        }
    }

    private String formatarChave(String chave) {
        String r = "";
        for (int i = 0; i < chave.length(); i++) {
            r += chave.charAt(i);
            if ((i + 1) % 4 == 0) r += " ";
        }
        return r.trim();
    }

    private String linha(String texto, String inicio) {
        for (String l : texto.split("\n")) {
            if (l.startsWith(inicio)) return l;
        }
        return "";
    }

    private String antes(String texto, String marcador) {
        int i = texto.indexOf(marcador);
        if (i < 0) return texto;
        return texto.substring(0, i);
    }

    private String depois(String texto, String marcador) {
        int i = texto.indexOf(marcador);
        if (i < 0) return "";
        return texto.substring(i + marcador.length());
    }

    private String entre(String texto, String inicio, String fim) {
        String resto = depois(texto, inicio);
        int i = resto.indexOf(fim);
        if (i < 0) return resto;
        return resto.substring(0, i);
    }

    private String cortar(String texto, int tamanho) {
        if (texto.length() <= tamanho) return texto;
        return texto.substring(0, tamanho - 3) + "...";
    }

    private String totalAtualTexto() {
        try {
            return moeda(valor(preco) * inteiro(qtd));
        } catch (Exception e) {
            return "0,00";
        }
    }

    private String valorNotaAtualTexto() {
        try {
            double total = valor(preco) * inteiro(qtd);
            double desc = vazio(desconto) ? 0 : valor(desconto);
            double icms = total * aliquotaIcmsPorData();
            return moeda(total + icms - desc);
        } catch (Exception e) {
            return "0,00";
        }
    }

    private String numero(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }

    private String moeda(double valor) {
        return numero(valor).replace(".", ",");
    }

    private String percentual(double aliquota) {
        return moeda(aliquota * 100) + "%";
    }

    private String gerarChaveAcesso() {
        String base = "2526069999999900019955001000000001";
        long agora = System.currentTimeMillis() % 100000000L;
        String codigo = String.valueOf(agora);
        while (codigo.length() < 8) codigo = "0" + codigo;
        String chave = base + codigo;
        while (chave.length() < 44) chave += "0";
        if (chave.length() > 44) chave = chave.substring(0, 44);
        return chave;
    }

    private void avisar(String texto, String cor) {
        // Mostra aviso temporário no canto da tela principal.
        if (notificacao == null) return;
        notificacao.setText(texto);
        notificacao.setStyle(
                "-fx-background-color: " + cor + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 16;" +
                "-fx-background-radius: 9;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.28), 14, 0, 0, 4);"
        );
        notificacao.setVisible(true);
        PauseTransition tempo = new PauseTransition(Duration.seconds(4));
        tempo.setOnFinished(e -> notificacao.setVisible(false));
        tempo.play();
    }

    private void avisarErro(String texto) {
        avisar(texto, RED);
    }

    private void avisarOk(String texto) {
        avisar(texto, GREEN);
    }

    private void avisarAtencao(String texto) {
        avisar(texto, ORANGE);
    }

    private boolean temNota() {
        // Confere se já existe XML e DANFE na memória.
        if (ultimoXml.isEmpty() || ultimoDanfe.isEmpty()) {
            saida.setText("Emita uma NF-e primeiro.");
            avisarAtencao("Emita uma NF-e primeiro.");
            return false;
        }
        return true;
    }

    private void verDanfe() {
        // Atualiza o preview e abre o PNG no visualizador padrão.
        try {
            File danfe = arquivoDanfe(ARQUIVO_DANFE_PNG);
            if (!danfe.exists()) {
                if (!temNota()) return;
                gerarImagemDanfe(ultimoDanfe);
            }
            imagemDanfe.setImage(new Image(danfe.toURI().toString()));
            if (java.awt.Desktop.isDesktopSupported()) {
                java.awt.Desktop.getDesktop().open(danfe);
            }
        } catch (Exception e) {
            saida.setText("DANFE não abriu.");
            avisarErro("DANFE não abriu.");
        }
    }

    private void baixarDanfe() {
        // Escreve novamente XML, TXT e PNG da última nota.
        if (!temNota()) return;
        try {
            salvarArquivosDaNota();
            saida.setText("Arquivos salvos.");
            avisarOk("Arquivos salvos.");
        } catch (Exception e) {
            saida.setText("DANFE não salvou.");
            avisarErro("Não consegui salvar o DANFE.");
        }
    }

    private void compartilharNota() {
        // Janela de envio dos arquivos gerados pela nota.
        if (!temNota()) return;
        try {
            salvarArquivosDaNota();
        } catch (Exception e) {
            saida.setText("Envio não preparado.");
            avisarErro("Não consegui preparar os arquivos para enviar.");
            return;
        }

        Stage janela = new Stage();
        janela.setTitle("Enviar NF-e");
        if (imagemDanfe != null && imagemDanfe.getScene() != null) {
            janela.initOwner(imagemDanfe.getScene().getWindow());
        }
        janela.initModality(Modality.APPLICATION_MODAL);

        Label titulo = new Label("Enviar nota fiscal");
        titulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " + NAVY + ";");

        Label texto = new Label("");
        texto.setWrapText(true);
        texto.setStyle("-fx-text-fill: " + GRAY + "; -fx-font-size: 13px;");

        Label status = new Label("");
        status.setWrapText(true);
        status.setStyle("-fx-text-fill: #10213d; -fx-font-size: 12px;");

        Button email = botao("E-mail", GREEN);
        Button outrosApps = botao("Outros apps", ORANGE);
        Button fechar = botao("Fechar", GRAY);

        email.setOnAction(e -> abrirEmailCompartilhamento(status));
        outrosApps.setOnAction(e -> abrirOutrosAppsCompartilhamento(status));
        fechar.setOnAction(e -> janela.close());

        HBox botoes = new HBox(12, email, outrosApps, fechar);
        VBox caixa = new VBox(16, titulo, texto, botoes, status);
        caixa.setStyle("-fx-background-color: #e8ebf2; -fx-padding: 24;");
        janela.setScene(new Scene(caixa, 620, 260));
        janela.setResizable(false);
        janela.centerOnScreen();
        janela.showAndWait();
    }

    private void salvarArquivosDaNota() throws Exception {
        // Grava os três arquivos da nota atual.
        FileWriter xml = new FileWriter(arquivoXml());
        xml.write(ultimoXml);
        xml.close();

        FileWriter arquivo = new FileWriter(arquivoDanfe(ARQUIVO_DANFE_TXT));
        arquivo.write(ultimoDanfe);
        arquivo.close();

        gerarImagemDanfe(ultimoDanfe);
        imagemDanfe.setImage(new Image(arquivoDanfe(ARQUIVO_DANFE_PNG).toURI().toString()));
    }

    private void abrirEmailCompartilhamento(Label status) {
        try {
            boolean abriu = abrirOutlookComAnexos();
            if (abriu) {
                status.setText("E-mail aberto.");
                return;
            }
            status.setText("Tente por outros apps.");
        } catch (Exception e) {
            status.setText("Tente por outros apps.");
        }
    }

    private boolean abrirOutlookComAnexos() {
        // Usa automação do Outlook para abrir e-mail com XML, PNG e TXT anexados.
        try {
            String assunto = "NF-e 000001 - MotoPeças Brasil";
            String corpo = "Olá,\r\n\r\nSegue em anexo a NF-e emitida pelo MotoPeças Brasil.\r\n\r\nArquivos anexados:\r\n- XML da NF-e\r\n- DANFE em imagem\r\n- DANFE em texto\r\n";
            String comando =
                    "$outlook = New-Object -ComObject Outlook.Application; " +
                    "$mail = $outlook.CreateItem(0); " +
                    "$mail.Subject = '" + textoPowerShell(assunto) + "'; " +
                    "$mail.Body = '" + textoPowerShell(corpo) + "'; " +
                    "$mail.Attachments.Add('" + textoPowerShell(arquivoXml().getAbsolutePath()) + "') | Out-Null; " +
                    "$mail.Attachments.Add('" + textoPowerShell(arquivoDanfe(ARQUIVO_DANFE_PNG).getAbsolutePath()) + "') | Out-Null; " +
                    "$mail.Attachments.Add('" + textoPowerShell(arquivoDanfe(ARQUIVO_DANFE_TXT).getAbsolutePath()) + "') | Out-Null; " +
                    "$mail.Display();";

            Process processo = new ProcessBuilder("powershell", "-NoProfile", "-Command", comando).start();
            return processo.waitFor() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    private void abrirOutrosAppsCompartilhamento(Label status) {
        // Abre o seletor de aplicativos do Windows para o DANFE em PNG.
        try {
            File danfe = arquivoDanfe(ARQUIVO_DANFE_PNG).getAbsoluteFile();
            if (!danfe.exists()) {
                status.setText("Emita a nota primeiro.");
                return;
            }
            new ProcessBuilder(
                    "rundll32.exe",
                    "shell32.dll,OpenAs_RunDLL",
                    danfe.getAbsolutePath()
            ).start();
            status.setText("");
        } catch (Exception e) {
            status.setText("Não abriu.");
        }
    }

    private String textoPowerShell(String texto) {
        return texto.replace("'", "''");
    }

    private void buscarCep() {
        // Consulta ViaCEP usando o CEP digitado na tela principal.
        String numero = cep.getText().replace("-", "").trim();
        if (numero.length() != 8) return;
        try {
            URL url = new URL("https://viacep.com.br/ws/" + numero + "/json/");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            Scanner sc = new Scanner(con.getInputStream(), "UTF-8");
            String json = "";
            while (sc.hasNextLine()) json += sc.nextLine();
            sc.close();
            if (json.contains("\"erro\"")) {
                saida.setText("Não achei esse CEP.");
                avisarAtencao("Não achei esse CEP.");
                return;
            }
            cidade.setText(pegar(json, "localidade") + "/" + pegar(json, "uf"));
            endereco.setText(pegar(json, "logradouro") + " - " + pegar(json, "bairro"));
            cep.setText(numero.substring(0, 5) + "-" + numero.substring(5));
        } catch (Exception e) {
            saida.setText("CEP não consultou.");
            avisarErro("Não consegui consultar o CEP agora.");
        }
    }

    private void buscarCepCadastro(TextField campoCep, TextField campoLogradouro, TextField campoBairro,
                                   TextField campoCidade, ComboBox<String> campoUf, Label aviso) {
        // Consulta ViaCEP dentro da janela de novo cliente.
        String numero = campoCep.getText().replace("-", "").trim();
        if (numero.length() != 8) return;
        try {
            URL url = new URL("https://viacep.com.br/ws/" + numero + "/json/");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            Scanner sc = new Scanner(con.getInputStream(), "UTF-8");
            String json = "";
            while (sc.hasNextLine()) json += sc.nextLine();
            sc.close();
            if (json.contains("\"erro\"")) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Não achei esse CEP.");
                return;
            }
            campoLogradouro.setText(pegar(json, "logradouro"));
            campoBairro.setText(pegar(json, "bairro"));
            campoCidade.setText(pegar(json, "localidade"));
            campoUf.setValue(pegar(json, "uf"));
            campoCep.setText(numero.substring(0, 5) + "-" + numero.substring(5));
            aviso.setStyle("-fx-text-fill: " + GREEN + ";");
            aviso.setText("Endereço preenchido.");
        } catch (Exception e) {
            aviso.setStyle("-fx-text-fill: " + RED + ";");
            aviso.setText("CEP não consultou.");
        }
    }

    private void completarCidadeCadastro(TextField campoCep, TextField campoCidade, TextField campoLogradouro,
                                         TextField campoBairro, ComboBox<String> campoUf) {
        // Preenchimento rápido para cidades usadas nos testes.
        String c = campoCidade.getText().toLowerCase();
        if (c.startsWith("sol")) {
            campoCep.setText("58225-000");
            campoCidade.setText("Solânea");
            campoUf.setValue("PB");
            campoBairro.setText("Centro");
            campoLogradouro.setText("Centro");
        }
        if (c.startsWith("joa") || c.startsWith("joã")) {
            campoCep.setText("58000-000");
            campoCidade.setText("João Pessoa");
            campoUf.setValue("PB");
            campoBairro.setText("Centro");
            campoLogradouro.setText("Centro");
        }
        if (c.startsWith("cam")) {
            campoCep.setText("58400-000");
            campoCidade.setText("Campina Grande");
            campoUf.setValue("PB");
            campoBairro.setText("Centro");
            campoLogradouro.setText("Centro");
        }
    }

    private void buscarCepAdmin(TextField campoCep, TextField campoEndereco, TextField campoCidade, Label aviso) {
        // Consulta ViaCEP dentro da janela de novo administrador.
        String numero = campoCep.getText().replaceAll("\\D", "");
        if (numero.length() != 8) return;
        try {
            URL url = new URL("https://viacep.com.br/ws/" + numero + "/json/");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            Scanner sc = new Scanner(con.getInputStream(), "UTF-8");
            String json = "";
            while (sc.hasNextLine()) json += sc.nextLine();
            sc.close();
            if (json.contains("\"erro\"")) {
                aviso.setStyle("-fx-text-fill: " + RED + ";");
                aviso.setText("Não achei esse CEP.");
                return;
            }
            campoEndereco.setText(pegar(json, "logradouro") + " - " + pegar(json, "bairro"));
            campoCidade.setText(pegar(json, "localidade") + "/" + pegar(json, "uf"));
            campoCep.setText(numero.substring(0, 5) + "-" + numero.substring(5));
            aviso.setStyle("-fx-text-fill: " + GREEN + ";");
            aviso.setText("Endereço preenchido.");
        } catch (Exception e) {
            aviso.setStyle("-fx-text-fill: " + RED + ";");
            aviso.setText("CEP não consultou.");
        }
    }

    private void completarCidadeAdmin(TextField campoCep, TextField campoEndereco, TextField campoCidade) {
        // Preenchimento rápido de cidade no cadastro de administrador.
        String c = campoCidade.getText().toLowerCase();
        if (c.startsWith("sol")) preencherAdminEndereco(campoCep, campoEndereco, campoCidade, "58225-000", "Centro", "Solânea/PB");
        if (c.startsWith("joa") || c.startsWith("joã")) preencherAdminEndereco(campoCep, campoEndereco, campoCidade, "58000-000", "Centro", "João Pessoa/PB");
        if (c.startsWith("cam")) preencherAdminEndereco(campoCep, campoEndereco, campoCidade, "58400-000", "Centro", "Campina Grande/PB");
    }

    private void preencherAdminEndereco(TextField campoCep, TextField campoEndereco, TextField campoCidade,
                                        String cepTexto, String enderecoTexto, String cidadeTexto) {
        campoCep.setText(cepTexto);
        campoEndereco.setText(enderecoTexto);
        campoCidade.setText(cidadeTexto);
    }

    private void completarCidade() {
        // Preenchimento rápido de cidade na tela principal.
        String c = cidade.getText().toLowerCase();
        if (c.startsWith("sol")) preencher("58225-000", "Solânea/PB", "Centro");
        if (c.startsWith("joa") || c.startsWith("joã")) preencher("58000-000", "João Pessoa/PB", "Centro");
        if (c.startsWith("cam")) preencher("58400-000", "Campina Grande/PB", "Centro");
    }

    private void preencher(String cepTexto, String cidadeTexto, String endTexto) {
        cep.setText(cepTexto);
        cidade.setText(cidadeTexto);
        endereco.setText(endTexto);
    }

    private String pegar(String json, String chave) {
        int i = json.indexOf("\"" + chave + "\":");
        if (i < 0) return "";
        i = json.indexOf("\"", i + chave.length() + 3) + 1;
        return json.substring(i, json.indexOf("\"", i));
    }

    private boolean vazio(TextField t) {
        return t.getText().trim().isEmpty();
    }

    private double valor(TextField t) {
        return Double.parseDouble(t.getText().trim().replace(",", "."));
    }

    private int inteiro(TextField t) {
        return Integer.parseInt(t.getText().trim());
    }

    private double aliquotaIcmsPorData() {
        try {
            LocalDate data = LocalDate.parse(dataCompra.getText().trim());
            if (!data.isBefore(LocalDate.of(2024, 1, 1))) {
                return 0.20;
            }
            return 0.18;
        } catch (Exception e) {
            dataCompra.setText(LocalDate.now().toString());
            return 0.20;
        }
    }

    private void limparTela() {
        clienteSelecionado = null;
        nome.clear();
        doc.clear();
        cep.clear();
        cidade.clear();
        endereco.clear();
        codigo.clear();
        descricao.clear();
        ncm.clear();
        preco.clear();
        estoque.clear();
        qtd.clear();
        desconto.clear();
        dataCompra.setText(LocalDate.now().toString());
        adminPessoa.clear();
        adminUsuario.clear();
        adminSenhaNova.clear();
        adminCargo.clear();
        saida.clear();
        nome.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
