# Resumen
Este proyecto consiste en una aplicación de escritorio básica desarrollada en Java utilizando JavaFX. El objetivo de este ejercicio es aprender a integrar un menú desplegable (ComboBox), poblarlo con una lista de elementos (países) y recuperar de forma segura la opción seleccionada por el usuario para mostrarla dinámicamente en la interfaz gráfica.

## Características
Uso de ComboBox Genérico: Utiliza la parametrización de tipos (ComboBox<String>) para garantizar que el componente maneje estrictamente cadenas de texto, evitando errores de casteo en tiempo de ejecución.

Carga de Datos Dinámica: Agrega múltiples elementos en una sola instrucción utilizando el método .getItems().addAll().

Validación de Selección Nula: Implementa una estructura condicional que comprueba si la propiedad .getValue() devuelve un valor nulo (null), controlando el flujo en caso de que el usuario pulse el botón antes de haber elegido una opción.

Layout Columna Estándar: Organiza secuencialmente el botón, el cuadro desplegable y la etiqueta de salida usando el contenedor vertical VBox.
