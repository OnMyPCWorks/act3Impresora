public class Impresora {

    // Campos privados (encapsulación)
    private int nivelToner;           // 0 - 100
    private int paginasImpresas;
    private boolean dobleCara;

    // Constructor
    public Impresora(int nivelToner, boolean dobleCara) {
        if (nivelToner < 0 || nivelToner > 100) {
            this.nivelToner = 100;
        } else {
            this.nivelToner = nivelToner;
        }
        this.dobleCara = dobleCara;
        this.paginasImpresas = 0;
    }

    // a) Añadir tóner
    public int anadirToner(int cantidad) {
        if (cantidad < 0 || cantidad > 100) {
            return -1;
        }

        if (this.nivelToner + cantidad > 100) {
            return -1;
        }
        this.nivelToner += cantidad;
        return this.nivelToner;
    }

    // b) Imprimir páginas
    public int imprimirPaginas(int paginas) {
        int paginasAImprimir;
        if (dobleCara) {
            paginasAImprimir = (paginas / 2) + (paginas % 2);
        } else {
            paginasAImprimir = paginas;
        }

        this.paginasImpresas += paginasAImprimir;
        return paginasAImprimir;
    }

    // c) Getter
    public int getPaginasImpresas() {
        return paginasImpresas;
    }

    // Getters extra (opcionales)
    public int getNivelToner() {
        return nivelToner;
    }

    public boolean isDobleCara() {
        return dobleCara;
    }
}
