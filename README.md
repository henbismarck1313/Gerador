# Gerador (Android Kotlin + Jetpack Compose + Tema Escuro)

Aplicativo Android nativo compatível com smartphones, TV Box (`LEANBACK_LAUNCHER`) e emuladores Android. Visual escuro moderno com ícone e banner personalizados (cadeado aberto no canto inferior direito).

## O que o app faz
- Tela principal limpa: apenas o botão **Gerar .Config** e os 20 arquivos gerados abaixo (`001.config` a `020.config`).
- Sequência automática persistida: o próximo toque continua em `021.config` a `040.config`.
- Se uma pasta SAF for escolhida na aba **Ajustes**, cada toque grava automaticamente todos os arquivos `.config` (UTF-8 sem BOM, LF `\n`) + `batch_log_*.csv`.
- Nome do APK gerado: **`Gerador.apk`**.

## Imagens incluídas automaticamente no ZIP
- `app/src/main/res/drawable/ic_launcher.png` (512 × 512)
- `app/src/main/res/drawable/tv_banner.png` (320 × 180)

## Compilar no GitHub Actions
1. Suba o conteúdo da pasta `GeradorAndroid` para um novo repositório no GitHub.
2. Crie `.github/workflows/build-apk.yml` (se o upload pelo site não subir a pasta oculta `.github`).
3. Na aba **Actions**, aguarde o ícone verde e baixe **`Gerador-apk`** contendo **`Gerador.apk`**.

## Compilar no Android Studio
1. Extraia o ZIP e abra a pasta `GeradorAndroid` no Android Studio (Ladybug ou superior).
2. Execute **Build -> Build Bundle(s) / APK(s) -> Build APK(s)**.
