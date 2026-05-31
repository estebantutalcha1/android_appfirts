# Ejemplo Tienda Android

Una aplicación de ejemplo para una tienda, desarrollada en Android utilizando **Jetpack Compose**. Esta aplicación incluye flujo de autenticación (Login y Registro), una pantalla principal de categorías y listado de productos en formato de tabla.

## Características

- **Autenticación**: Pantallas de inicio de sesión y registro con validación básica.
- **Navegación**: Implementación de `Jetpack Navigation` para un flujo fluido entre pantallas.
- **Diseño Profesional**: Tema personalizado basado en el color azul corporativo.
- **Tablas de Productos**: Visualización organizada de inventario por categorías (Aseo, Papas, Gaseosas, Zenú).
- **Código Limpio**: Siguiendo las mejores prácticas de desarrollo, incluyendo la externalización de strings y uso de componentes reutilizables.

## Tecnologías Utilizadas

- **Kotlin**: Lenguaje principal.
- **Jetpack Compose**: Para la interfaz de usuario moderna y declarativa.
- **Material Design 3**: Sistema de diseño de Google.
- **Jetpack Navigation**: Manejo de rutas y navegación.

## Estructura del Proyecto

- `MainActivity.kt`: Punto de entrada y configuración del NavHost.
- `LoginScreen.kt`: Pantalla de autenticación.
- `RegistroScreen.kt`: Pantalla de creación de cuenta.
- `HomeScreen.kt`: Menú principal de categorías.
- `CategoryScreens.kt`: Lógica común y pantallas específicas para cada departamento.
- `ui/theme/`: Definición de colores, tipografía y tema de la aplicación.

## Instalación

1. Clona este repositorio.
2. Abre el proyecto en **Android Studio (versión Jellyfish o superior)**.
3. Sincroniza el proyecto con los archivos de Gradle.
4. Ejecuta la aplicación en un emulador o dispositivo físico.

---
Desarrollado como ejemplo de una aplicación móvil profesional.
