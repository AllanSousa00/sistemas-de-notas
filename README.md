# NFPeças Moto

Sistema desktop em JavaFX para uma loja de motopeças cadastrar clientes, controlar peças, vender e gerar uma NF-e de estudo.

Ele não envia nada para a SEFAZ de verdade. A ideia aqui é aprender o caminho completo: cliente, peça, venda, XML, DANFE e arquivos organizados.

Base usada para manter o código mais simples:
[playlist JavaFX](https://youtube.com/playlist?list=PLqs4l_WmH-7CuxXcAJkTxJU20c2yqHKDz)

## O que tem no projeto

- `MainApp.java`, `Cliente.java`, `Produto.java` — código Java do sistema.
- `assets/produtos/` — imagens das peças que aparecem na tela de produtos.
- `arquivos/xml/` — XML da NF-e.
- `arquivos/danfe/` — DANFE em texto e imagem.

## Como compilar

```bat
javac --module-path javafx-sdk/lib --add-modules javafx.controls -d build *.java
```

## Como abrir

```bat
java --module-path javafx-sdk/lib --add-modules javafx.controls -cp build MainApp
```

## O que já funciona

- Login com cargos.
- Cadastro e busca de clientes.
- Cadastro e busca de peças.
- Consulta de CEP pelo ViaCEP.
- Cálculo automático de venda, ICMS, desconto e estoque.
- Emissão de XML simples de NF-e.
- DANFE em imagem.
- Envio por e-mail com anexos, quando o Outlook deixa.
- Envio por outros aplicativos usando a janela do Windows.

## Como o projeto foi montado

1. Janela principal em JavaFX.
2. Login do operador.
3. Classes de cliente e produto.
4. Formulário de venda.
5. Cálculo de total, ICMS e desconto.
6. XML da NF-e.
7. DANFE.
8. Organização dos arquivos em pastas separadas.
