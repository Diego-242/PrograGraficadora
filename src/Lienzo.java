public class Lienzo {
    public static final int ANCHO_MAXIMO = 120;
    public static final int ALTO_MAXIMO = 80;

    private int anchoPixeles;
    private int altoPixeles;
    private String[][] cuadricula;

    public Lienzo(int anchoPixeles, int altoPixeles) {
        this.anchoPixeles = Math.max(1, Math.min(anchoPixeles, ANCHO_MAXIMO));
        this.altoPixeles = Math.max(1, Math.min(altoPixeles, ALTO_MAXIMO));
        cuadricula = new String[this.altoPixeles][this.anchoPixeles];
        llenarVacio();
    }

    private void llenarVacio() {
        for (int i = 0; i < altoPixeles; i++) {
            for (int j = 0; j < anchoPixeles; j++) {
                cuadricula[i][j] = "[ ]";
            }
        }
    }

    public void agrandar(int columnas, int filas) {
        int nuevoAncho = (int) Math.min(ANCHO_MAXIMO, anchoPixeles + (long) Math.max(0, columnas));
        int nuevoAlto = (int) Math.min(ALTO_MAXIMO, altoPixeles + (long) Math.max(0, filas));
        redimensionar(nuevoAncho, nuevoAlto);
    }

    public void achicar(int columnas, int filas) {
        int nuevoAncho = Math.max(1, anchoPixeles - Math.max(0, columnas));
        int nuevoAlto = Math.max(1, altoPixeles - Math.max(0, filas));
        redimensionar(nuevoAncho, nuevoAlto);
    }

    private void redimensionar(int nuevoAncho, int nuevoAlto) {
        String[][] nueva = new String[nuevoAlto][nuevoAncho];
        for (int i = 0; i < nuevoAlto; i++) {
            for (int j = 0; j < nuevoAncho; j++) {
                if (i < altoPixeles && j < anchoPixeles) {
                    nueva[i][j] = cuadricula[i][j];
                } else {
                    nueva[i][j] = "[ ]";
                }
            }
        }
        cuadricula = nueva;
        anchoPixeles = nuevoAncho;
        altoPixeles = nuevoAlto;
    }

    public int getAnchoPixeles() {
        return anchoPixeles;
    }

    public int getAltoPixeles() {
        return altoPixeles;
    }

    public int getAncho() {
        return anchoPixeles;
    }

    public int getLargo() {
        return altoPixeles;
    }

    public boolean esCoordenadaValida(int coordenadaX, int coordenadaY) {
        return coordenadaX >= 0 && coordenadaX < anchoPixeles && coordenadaY >= 0 && coordenadaY < altoPixeles;
    }

    public void modificarPixel(int coordenadaX, int coordenadaY, String caracterVisual) {
        if (!esCoordenadaValida(coordenadaX, coordenadaY)) {
            return;
        }
        if (caracterVisual == null || caracterVisual.length() != 1) {
            return;
        }
        cuadricula[coordenadaY][coordenadaX] = "[" + caracterVisual + "]";
    }

    public void modificarCelda(int x, int y, String caracter) {
        modificarPixel(x, y, caracter);
    }

    public void imprimirEnConsola() {
        mostrarTerminal();
    }

    public void mostrarTerminal() {
        System.out.print("   ");
        for (int j = 0; j < anchoPixeles; j++) {
            System.out.print(String.format("%3d", j));
        }
        System.out.println();

        for (int i = 0; i < altoPixeles; i++) {
            System.out.print(String.format("%2d ", i));
            for (int j = 0; j < anchoPixeles; j++) {
                System.out.print(cuadricula[i][j]);
            }
            System.out.println();
        }
    }
}
