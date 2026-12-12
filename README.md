# Graficadora

Aplicación de consola en Java para dibujar y borrar líneas sobre una cuadrícula. Puedes agrandar o achicar el lienzo y conservar las celdas que sigan dentro del área visible.

## Ejecutar

Requiere JDK 17 o posterior. Desde la raíz del repositorio:

```text
javac -encoding UTF-8 -d out src/Borrador.java src/InstrumentoGrafico.java src/Lapiz.java src/Lienzo.java src/Main.java
java -cp out Main
```

Prueba con un lienzo de 12 columnas y 7 filas. Elige **1** para dibujar una línea desde `(0, 0)` hasta `(11, 6)`. La esquina superior izquierda es `(0, 0)`. Usa **2** con las mismas coordenadas para borrar el trazo o **3** para agrandar el lienzo.

El ancho disponible es de 1 a 120 columnas y el alto de 1 a 80 filas. Las coordenadas de una línea pueden salir del lienzo. El programa dibuja el tramo visible.

## Diseño

- `Lienzo` almacena las celdas y conserva el área común al redimensionar.
- `InstrumentoGrafico` calcula las celdas del segmento mediante interpolación y redondeo. Limita los pasos al rango visible del eje principal.
- `Lapiz` y `Borrador` usan el mismo cálculo con distintos símbolos.
- `Main` valida las entradas y presenta el menú de consola.
