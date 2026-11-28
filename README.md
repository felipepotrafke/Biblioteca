# Biblioteca

Aplicativo Android didático, desenvolvido em Kotlin, com uma lista de livros,
busca por título ou autor e cadastro de novos livros em memória.

## Estrutura

- `app/src/main/java/com/example/biblioteca/MainActivity.kt`: carrega a tela,
  exibe os livros e filtra a lista conforme a busca.
- `app/src/main/java/com/example/biblioteca/AddBookActivity.kt`: valida e
  devolve o livro cadastrado à tela principal.
- `app/src/main/res/layout/`: layouts XML das duas telas.
- `app/src/main/res/values/strings.xml`: textos da interface.

## Executar

Abra o projeto no Android Studio, aguarde a sincronização do Gradle, selecione
um emulador ou dispositivo e execute o app. Também é possível compilar com:

```shell
./gradlew assembleDebug
```

O cadastro é mantido em uma lista Kotlin enquanto a atividade principal estiver
em execução; os livros adicionados não são persistidos após fechar o aplicativo.
