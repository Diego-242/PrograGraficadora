public abstract class InstrumentoGrafico {
    protected Lienzo lienzoAsignado;
    protected int posicionActualX;
    protected int posicionActualY;
    protected boolean estaAsentado;
    protected String simboloTrazo;

    public InstrumentoGrafico(Lienzo lienzo, String simboloTrazo) {
        this.lienzoAsignado = lienzo;
        this.simboloTrazo = simboloTrazo;
        this.posicionActualX = 0;
        this.posicionActualY = 0;
        this.estaAsentado = false;
    }

    public void levantar() {
        this.estaAsentado = false;
    }

    public void asentar() {
        this.estaAsentado = true;
    }

    public void moverA(int destinoX, int destinoY) {
        if (!estaAsentado) {
            this.posicionActualX = destinoX;
            this.posicionActualY = destinoY;
            return;
        }

        trazarLinea(posicionActualX, posicionActualY, destinoX, destinoY);
        this.posicionActualX = destinoX;
        this.posicionActualY = destinoY;
    }

    protected void trazarLinea(int x1, int y1, int x2, int y2) {
        aplicar(lienzoAsignado, x1, y1, x2, y2);
    }

    public boolean verificarLimites(Lienzo lienzo, int x, int y) {
        if (lienzo == null) {
            return false;
        }
        return lienzo.esCoordenadaValida(x, y);
    }

    public void aplicar(Lienzo lienzo, int x1, int y1, int x2, int y2) {
        if (lienzo == null) {
            return;
        }
        long dx = (long) x2 - x1;
        long dy = (long) y2 - y1;
        long pasos = Math.max(Math.abs(dx), Math.abs(dy));
        if (pasos == 0) {
            lienzo.modificarPixel(x1, y1, simboloTrazo);
            return;
        }

        // Limitar el eje dominante evita recorrer miles de celdas invisibles.
        boolean dominaX = Math.abs(dx) == pasos;
        long origen = dominaX ? x1 : y1;
        long ultimoIndice = dominaX ? lienzo.getAncho() - 1L : lienzo.getLargo() - 1L;
        boolean avanza = (dominaX ? dx : dy) > 0;
        long primero = Math.max(0, avanza ? -origen : origen - ultimoIndice);
        long ultimo = Math.min(pasos, avanza ? ultimoIndice - origen : origen);
        for (long i = primero; i <= ultimo; i++) {
            int x = (int) (x1 + Math.round(i * (double) dx / pasos));
            int y = (int) (y1 + Math.round(i * (double) dy / pasos));
            lienzo.modificarPixel(x, y, simboloTrazo);
        }
    }
}
