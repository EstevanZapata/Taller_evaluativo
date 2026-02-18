# Taller Evaluativo: Kotlin Fundamentals

Este repositorio contiene la solución al taller de fundamentos de Kotlin, cubriendo desde conceptos básicos hasta Programación Orientada a Objetos (POO) y Lambdas.

## 👤 Información del Estudiante
* **Nombre:** Juan Estevan Zapata Correa
* **Fecha:** 17 de Febrero, 2026

---

## 🚀 Instrucciones de Ejecución

Para ejecutar los archivos de este taller, puedes seguir cualquiera de estos métodos:

### Opción 1: Kotlin Playground (Online)
1. Copia el contenido de cualquier archivo `.kt` (ej: `A1_basicos.kt`).
2. Pégalo en [play.kotlinlang.org](https://play.kotlinlang.org/).
3. Presiona el botón **Run**.

### Opción 2: IntelliJ IDEA / Android Studio
1. Abre la carpeta `taller-kotlin` como un nuevo proyecto.
2. Navega hasta la carpeta de la actividad deseada.
3. Haz clic derecho sobre el archivo `.kt` y selecciona **Run 'ArchivoKt'**.

---

## 📂 Estructura del Proyecto
* `actividad1_basicos/`: Variables y funciones de presentación.
* `actividad2_condicionales_null/`: Lógica de envíos con manejo de nulos.
* `actividad3_poo/`: Modelado de clases para inventario.
* `actividad4_lambdas/`: Filtros dinámicos usando funciones de orden superior.
* `RESPUESTAS.md`: Cuestionario teórico resuelto.

---

## 💬 Entregable C — Mini-Retro

### 1. ¿Qué fue lo más difícil?
Lo más desafiante fue integrar la **nullabilidad** con los condicionales en la actividad de envíos. Asegurarse de que el código no se rompiera al recibir un cupón `null` requiere entender bien el flujo del operador Elvis y las llamadas seguras.

### 2. ¿Qué concepto aplicarías en una app Android real?
Definitivamente el **manejo de nullabilidad**. En Android, los datos que vienen de bases de datos o APIs externas a menudo pueden ser nulos, y usar `String?` con operadores seguros previene que la aplicación se cierre inesperadamente (Crash).

### 3. Aprendizajes clave
* **Inmutabilidad:** Entender que usar `val` por defecto hace el código más predecible y seguro.
* **Sintaxis Expresiva:** Cómo `when` y las funciones de una sola línea hacen el código mucho más limpio que en otros lenguajes.
* **POO en Kotlin:** La simplicidad para declarar clases y propiedades en comparación con Java.

---
**Estado final de entrega:** ✅ Completado y probado.