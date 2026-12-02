# Biblioteca

Aplicativo Android didático para consultar e cadastrar livros. Foi desenvolvido
em Kotlin, com interface em layouts XML.

## Funcionalidades

- Exibe uma lista inicial de livros de exemplo.
- Permite buscar livros por título ou autor, sem diferenciar maiúsculas de
  minúsculas.
- Permite cadastrar um livro com título obrigatório e autor opcional.
- Mostra o autor junto ao título quando ele foi informado.

## Tecnologias

- Kotlin e Android SDK.
- Interface construída com layouts XML e ConstraintLayout.
- Android Gradle Plugin `8.13.2` e Kotlin `2.2.21`.
- `minSdk`: 23; `targetSdk`: 34; `compileSdk`: 36.

## Estrutura do projeto

- `app/src/main/java/com/example/biblioteca/Book.kt`: modelo de dados do livro
  e formatação do texto exibido na lista.
- `app/src/main/java/com/example/biblioteca/MainActivity.kt`: tela principal,
  lista inicial, busca e recebimento dos livros cadastrados.
- `app/src/main/java/com/example/biblioteca/AddBookActivity.kt`: formulário,
  validação do título e retorno dos dados à tela principal.
- `app/src/main/res/layout/activity_main.xml`: layout da tela principal.
- `app/src/main/res/layout/activity_add_book.xml`: layout do formulário.
- `app/src/main/res/values/strings.xml`: textos da interface.
- `app/src/main/AndroidManifest.xml`: declaração das telas e da tela inicial
  do aplicativo.

## Executar

1. Abra o projeto no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Selecione um emulador ou dispositivo Android.
4. Execute a configuração `app`.

Também é possível compilar uma versão de depuração pela raiz do projeto:

```shell
./gradlew assembleDebug
```

O APK gerado fica em `app/build/outputs/apk/debug/`.

## Limitações atuais

Os livros são mantidos apenas em memória durante a execução do aplicativo.
Livros adicionados não são salvos em banco de dados e deixam de existir quando
o processo do app é encerrado.

Este projeto é um aplicativo Android, não um site. Portanto, não pode ser
publicado como aplicativo funcional no GitHub Pages sem a criação de uma versão
web separada.
