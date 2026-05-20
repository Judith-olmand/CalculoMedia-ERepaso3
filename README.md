# Cálculo de Media con Arrays (Repaso 3)

Programa en Java que captura una serie de datos numéricos en una estructura de almacenamiento fija (Array) para calcular estadísticas básicas.

## 🚀 Funcionalidades
* **Almacenamiento Estructurado:** Utiliza un array de tamaño fijo (`int[5]`) para organizar los números ingresados.
* **Validación de Entrada Continua:** Emplea un bucle `do-while` combinado con un bloque `try-catch` para asegurar que el programa no avance hasta haber recolectado 5 números enteros válidos.
* **Cálculo Estadístico:** Realiza el sumatorio total de los elementos del array y calcula la media aritmética.
* **Reporte de Datos:** Muestra por consola la lista de números ingresados, la suma total y el promedio resultante.

## 🛠️ Estructura técnica
El programa aplica lógica de persistencia temporal y control de excepciones:
* **`do-while` con Contador:** Garantiza que el índice del array solo aumente cuando la entrada del usuario es exitosa.
* **Bucle `for`:** Recorre el array de forma eficiente utilizando la propiedad `.length` para el cálculo de la suma.
* **Gestión de Errores (`InputMismatchException`)**: Filtra entradas inválidas y limpia el búfer del scanner para permitir un nuevo intento de entrada sin romper el flujo.