# Reglas R8/ProGuard para MisGastos.
# La app no usa reflexión ni librerías de serialización, por lo que no requiere reglas extra.
# Conserva la información de línea para poder leer stack traces de producción.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
