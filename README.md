# NFPeças Moto

Sistema desktop em JavaFX para uma loja de motopeças cadastrar clientes, controlar peças, fazer vendas e gerar uma NF-e de estudo.

Este projeto não envia nota para a SEFAZ. Ele foi feito para aprender o caminho de um sistema comercial: cadastro, venda, estoque, XML, DANFE e organização dos arquivos.

## Código principal

- `MainApp.java`: tela principal, login, venda, emissão, DANFE e ações do sistema.
- `Cliente.java`: dados do cliente.
- `Produto.java`: dados das peças.
- `assets/produtos/`: imagens usadas na tela de produtos.
- `material/`: material de estudo usado como apoio.

## Como rodar

Você precisa ter o Java e o JavaFX configurados.

Compile:

```bat
javac --module-path javafx-sdk/lib --add-modules javafx.controls -d build *.java
```

Abra:

```bat
java --module-path javafx-sdk/lib --add-modules javafx.controls -cp build MainApp
```

## O que o sistema faz

- Login com cargos.
- Cadastro e busca de clientes.
- Cadastro e busca de peças.
- Consulta de CEP pelo ViaCEP.
- Preenchimento automático de endereço quando possível.
- Controle simples de estoque.
- Cálculo de venda, desconto e ICMS.
- Geração de XML de NF-e para estudo.
- Geração de DANFE em imagem.
- Visualização do DANFE.
- Download dos arquivos gerados.
- Envio por e-mail ou por aplicativos do Windows, quando o computador permitir.

## Arquivos gerados

Durante o uso, o sistema pode gerar XML e DANFE nas pastas:

```text
arquivos/xml/
arquivos/danfe/
```

Esses arquivos são resultado do uso do programa e não ficam salvos no GitHub.

## Base de estudo

O projeto foi adaptado para o tema de uma loja de motopeças, usando uma estrutura mais simples de JavaFX.

Playlist usada como base de aprendizado:

[JavaFX básico — playlist no YouTube](https://youtube.com/playlist?list=PLqs4l_WmH-7CuxXcAJkTxJU20c2yqHKDz)

## Regras de uso

Este projeto é de estudo e pertence aos autores.

Não é permitido copiar, vender, publicar, modificar ou distribuir este projeto como se fosse seu sem autorização.

Também não é permitido usar este sistema como emissão fiscal real. Ele não assina XML, não transmite para a SEFAZ e não substitui um emissor fiscal oficial.

## Políticas de uso

Ao acessar, baixar ou utilizar este projeto, você concorda com as regras abaixo:

### Uso permitido

- Estudar o código.
- Executar o sistema localmente para aprendizado.
- Usar como referência em aulas, seminários ou apresentações, mantendo os créditos.
- Analisar a estrutura de telas, classes e fluxo de emissão simulada.

### Uso que precisa de autorização

- Publicar o projeto em outro repositório.
- Modificar o código e divulgar como versão própria.
- Usar imagens, telas ou partes do código em outro projeto público.
- Distribuir cópias para outras pessoas.
- Usar o sistema em trabalho comercial, loja, empresa ou atendimento real.
- Remover créditos dos autores.

### Uso proibido

- Vender o projeto.
- Apresentar o sistema como emissor fiscal oficial.
- Usar para gerar documento fiscal real.
- Dizer que o projeto foi feito por outra pessoa.
- Substituir os autores originais.
- Usar o nome do projeto para enganar usuários ou clientes.

### Responsabilidade

Este sistema é apenas uma simulação educacional. Qualquer uso fora do contexto de estudo é responsabilidade de quem usar.

Para emissão real de NF-e, é necessário seguir as regras da SEFAZ, usar certificado digital, assinatura XML, autorização oficial e validação contábil.

## Como pedir autorização

Para solicitar direitos de uso, envie um pedido informando:

- Nome completo.
- E-mail para resposta.
- Finalidade do uso.
- Onde o projeto será usado ou publicado.
- Se pretende modificar o código.
- Se haverá uso comercial.
- Quais créditos serão mantidos.

O pedido será analisado antes de qualquer autorização.

## Aviso importante

Receber o código ou acessar este repositório não significa autorização automática de uso.

Use somente para estudo, salvo se houver permissão por escrito dos autores.

## Créditos

Desenvolvido por Allan da Cruz Sousa e Paulo Gabriel.
