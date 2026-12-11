Proyecto Integrador: Sistema de Control de Inventario con Árbol Binario de Búsqueda (ABB)

Institución: Instituto Tecnológico Superior de Xalapa (ITSX)
Carrera: Ingeniería en Sistemas Computacionales
Asignatura: Estructura de Datos
Docente: Víctor Hugo Vásquez Herrera

Descripción del Proyecto

Esta aplicación de consola en Java simula el control de inventario de un almacén utilizando una estructura de datos no lineal: un Árbol Binario de Búsqueda (ABB).
Cada producto se guarda dinámicamente dentro de un nodo con su nombre, stock y precio. Para mantener el inventario ordenado alfabéticamente sin importar mayúsculas o minúsculas, el árbol compara los nombres usando el método compareToIgnoreCase() de Java:
• Rama izquierda (< 0): Productos cuyo nombre va antes en el alfabeto.
• Rama derecha (> 0): Productos cuyo nombre va después en el alfabeto.
• Duplicados (== 0): El sistema detecta si el producto ya existe y evita repetirlo.

Funcionalidades Principales

Mediante un menú interactivo en consola, el usuario puede realizar las siguientes operaciones en tiempo real:
1. Registrar / Insertar producto: Agrega un nuevo artículo respetando el orden alfabético del ABB.
2. Buscar producto por nombre: Localiza un artículo rápidamente aplicando búsqueda binaria (\(O(\log n)\)).
3. Dar de baja / Eliminar producto: Elimina productos manejando los tres escenarios posibles de un ABB:
	• Caso 1: Nodo hoja (sin hijos).
	• Caso 2: Nodo con un solo hijo.
	• Caso 3: Nodo con dos hijos (reemplazando mediante el sucesor inorden de la rama derecha).
4. Mostrar inventario completo (InOrder): Recorre el árbol en orden ascendente para imprimir todos los productos de la A a la Z.

Estructura del Código

• Producto.java: Define el modelo de datos (nombre, stock, precio) y su formato de impresión.
• Nodo.java: Representa cada nodo del árbol con su objeto Producto y sus referencias izq y der.
• ArbolBinarioBusqueda.java: Contiene toda la lógica de inserción, búsqueda, eliminación (3 casos) y recorrido InOrder.
• Main.java: Contiene el menú interactivo con Scanner para operar el sistema desde la consola.

Instrucciones de Compilación y Ejecución


Requisitos previos

• Tener instalado el Java Development Kit (JDK) versión 8 o superior.

Opción 1: Desde la Terminal (Consola)

1. Clona este repositorio o descarga los archivos fuente en tu computadora:bash
git clone https://github.com/tu-usuario/tu-repositorio.git
Usa el código con precaución.
2. Entra a la carpeta donde están los archivos .java (por ejemplo, src/):bash
cd tu-repositorio/src
Usa el código con precaución.
3. Compila todas las clases:bash
javac Producto.java Nodo.java ArbolBinarioBusqueda.java Main.java
Usa el código con precaución.
4. Ejecuta el programa:bash
java Main
Usa el código con precaución.

Opción 2: Desde un IDE (IntelliJ IDEA, NetBeans o Eclipse)

1. Abre la carpeta del proyecto en tu entorno de desarrollo.
2. Asegúrate de que los 4 archivos .java estén dentro de la carpeta src.
3. Abre Main.java y presiona el botón Run (o Shift + F10 en IntelliJ IDEA).
