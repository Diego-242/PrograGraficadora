import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ejecutar(scanner);
        } catch (NoSuchElementException finDeEntrada) {
            System.out.println();
        }
        System.out.println("Fin del programa.");
    }

    private static void ejecutar(Scanner scanner) {
        System.out.println("=== Graficadora ===");
        int ancho = leerEnRango(scanner, "Ancho", 1, Lienzo.ANCHO_MAXIMO);
        int largo = leerEnRango(scanner, "Alto", 1, Lienzo.ALTO_MAXIMO);
        Lienzo lienzo = new Lienzo(ancho, largo);
        InstrumentoGrafico lapiz = new Lapiz(lienzo);
        InstrumentoGrafico borrador = new Borrador(lienzo);

        lienzo.mostrarTerminal();

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero(scanner, "Opcion: ");

            switch (opcion) {
                case 1:
                    trazarLinea(scanner, lienzo, lapiz);
                    break;
                case 2:
                    trazarLinea(scanner, lienzo, borrador);
                    break;
                case 3:
                    agrandarLienzo(scanner, lienzo);
                    break;
                case 4:
                    achicarLienzo(scanner, lienzo);
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--- MENU ---");
        System.out.println("1) Dibujar linea (lapiz)");
        System.out.println("2) Borrar linea (borrador)");
        System.out.println("3) Agrandar lienzo");
        System.out.println("4) Achicar lienzo");
        System.out.println("5) Salir");
    }

    private static void agrandarLienzo(Scanner scanner, Lienzo lienzo) {
        int columnas = leerEnRango(scanner, "Columnas a agregar", 0, Lienzo.ANCHO_MAXIMO - lienzo.getAncho());
        int filas = leerEnRango(scanner, "Filas a agregar", 0, Lienzo.ALTO_MAXIMO - lienzo.getLargo());
        lienzo.agrandar(columnas, filas);
        System.out.println("Lienzo redimensionado a " + lienzo.getAncho() + " x " + lienzo.getLargo());
        lienzo.mostrarTerminal();
    }

    private static void achicarLienzo(Scanner scanner, Lienzo lienzo) {
        int columnas = leerEnRango(scanner, "Columnas a quitar", 0, lienzo.getAncho() - 1);
        int filas = leerEnRango(scanner, "Filas a quitar", 0, lienzo.getLargo() - 1);
        lienzo.achicar(columnas, filas);
        System.out.println("Lienzo redimensionado a " + lienzo.getAncho() + " x " + lienzo.getLargo());
        lienzo.mostrarTerminal();
    }

    private static void trazarLinea(Scanner scanner, Lienzo lienzo, InstrumentoGrafico instrumento) {
        int x1 = leerEntero(scanner, "x1: ");
        int y1 = leerEntero(scanner, "y1: ");
        int x2 = leerEntero(scanner, "x2: ");
        int y2 = leerEntero(scanner, "y2: ");

        instrumento.aplicar(lienzo, x1, y1, x2, y2);
        lienzo.mostrarTerminal();
    }

    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Valor invalido. " + mensaje);
        }
        return scanner.nextInt();
    }

    private static int leerEnRango(Scanner scanner, String etiqueta, int minimo, int maximo) {
        String mensaje = etiqueta + " (" + minimo + "–" + maximo + "): ";
        int valor = leerEntero(scanner, mensaje);
        while (valor < minimo || valor > maximo) {
            System.out.println("El valor está fuera del rango permitido.");
            valor = leerEntero(scanner, mensaje);
        }
        return valor;
    }
}
