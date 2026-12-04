# MotoPeças Brasil

Sistema desktop feito em JavaFX para simular o dia a dia de uma loja de peças de moto.

A ideia do projeto é treinar cadastro de cliente, cadastro de peça, venda, estoque, XML e DANFE. Ele parece um sistema de nota, mas ainda é um projeto de estudo.

Ele não envia nada para a SEFAZ e não deve ser usado como emissor fiscal real.

## Arquivos principais

- `MainApp.java` — tela principal, login, venda, emissão, DANFE e botões do sistema.
- `Cliente.java` — dados dos clientes.
- `Produto.java` — dados das peças.
- `assets/produtos/` — fotos das peças usadas no sistema.
- `material/` — material usado para estudar JavaFX.

## Como rodar

É preciso ter Java e JavaFX configurados no computador.

Jeito mais simples:

```bat
rodar.cmd
```

Para compilar:

```bat
javac --module-path javafx-sdk/lib --add-modules javafx.controls -d build *.java
```

Para abrir:

```bat
java --module-path javafx-sdk/lib --add-modules javafx.controls -cp build MainApp
```

## O que tem no sistema

- Login com cargos.
- Cadastro e busca de clientes.
- Cadastro e busca de peças.
- Busca de endereço pelo CEP.
- Controle básico de estoque.
- Cálculo de venda, desconto e ICMS.
- XML simples de NF-e.
- DANFE em imagem.
- Botões para ver, baixar e enviar os arquivos.

## Arquivos criados pelo programa

Quando uma nota é emitida, o sistema cria arquivos nestas pastas:

```text
arquivos/xml/
arquivos/danfe/
```

Esses arquivos são só resultado dos testes. Por isso não ficam no GitHub.

## Base de estudo

O projeto foi feito seguindo uma linha mais simples de JavaFX, adaptado para o tema de motopeças.

Playlist usada como base:

[JavaFX básico — YouTube](https://youtube.com/playlist?list=PLqs4l_WmH-7CuxXcAJkTxJU20c2yqHKDz)

## Uso do projeto

Pode estudar, abrir no computador, mexer no código para aprender e usar em apresentação escolar mantendo os créditos.

Agora, se for publicar em outro lugar, modificar e divulgar, vender, colocar em outro trabalho público ou usar em alguma loja de verdade, peça autorização antes.

Também não retire os nomes dos autores. O projeto deu trabalho pra caramba, então o mínimo é manter os créditos.

## Sobre nota fiscal real

Esse sistema não é emissor oficial.

Para emitir NF-e de verdade precisa de certificado digital, assinatura XML, comunicação com a SEFAZ, validação fiscal e acompanhamento de alguém que entenda da parte contábil.

Aqui é só para aprender o caminho.

## Como pedir autorização

Envie um pedido explicando:

- Seu nome.
- Seu e-mail.
- Como quer usar o projeto.
- Onde vai publicar ou apresentar.
- Se vai modificar alguma coisa.
- Se vai usar para algo comercial.
- Como pretende manter os créditos.

O pedido precisa ser analisado antes. Ter acesso ao código não significa autorização automática.

## Créditos

Desenvolvido por Allan da Cruz Sousa e Paulo Gabriel.

## Créditos, licenças e políticas

Consulte [CREDITOS_E_DIREITOS.md](CREDITOS_E_DIREITOS.md) para créditos, autoria, termos dos recursos de terceiros e observações sobre direitos de uso.