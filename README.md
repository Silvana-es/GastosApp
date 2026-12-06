# Mis Gastos

Aplicación móvil Android para administrar gastos personales. Proyecto de la actividad **AVS.04.01.01 Herramientas para empaquetado y despliegue** (UTEZ).

- Plantilla: Empty Activity con Jetpack Compose (Material 3)
- Arquitectura: MVVM (`model` / `repository` / `viewmodel` / `ui`)
- `applicationId`: `mx.edu.utez.misgastos` · `versionName` 1.0.0 · `versionCode` 1
- `minSdk` 26 · `targetSdk` 36 (requisito de Google Play para apps nuevas desde el 31/08/2026)

## Estructura

```
app/src/main/java/mx/edu/utez/misgastos/
├── MainActivity.kt
├── model/        Gasto.kt, Categoria.kt
├── repository/   GastoRepository.kt
├── viewmodel/    GastosViewModel.kt, GastosUiState.kt
├── ui/screens/   GastosScreen.kt
├── ui/components/ ResumenCard.kt, GastoItem.kt, FormularioGastoDialog.kt
├── ui/theme/     Color.kt, Theme.kt
└── util/         Formato.kt
```

## Generar el paquete

1. Abrir la carpeta en Android Studio y dejar que sincronice Gradle (si sugiere actualizar versiones, aceptar).
2. Crear el almacén de claves: *Build > Generate Signed App Bundle / APK > Create new...* (guardar el `.jks` fuera del repositorio).
3. Crear `keystore.properties` en la raíz (está en `.gitignore`):

```
storeFile=/ruta/segura/misgastos-release.jks
storePassword=********
keyAlias=misgastos
keyPassword=********
```

4. Generar el AAB firmado: `./gradlew bundleRelease`
   Salida: `app/build/outputs/bundle/release/app-release.aab`
5. APK para pruebas directas: `./gradlew assembleRelease`

## Control de versiones

Ramas `main` (estable) y `develop`; ramas `feature/*`; etiquetas `v1.0.0`. El `.aab` firmado se publica en la sección *Releases* del repositorio, no dentro del código fuente.
