public class MainEncapsulacion {

    public static void main(String[] args) {

        Impresora impresora = new Impresora(50, true);

        System.out.println("Nivel inicial de tóner: " + impresora.getNivelToner());

        int nuevoNivel = impresora.anadirToner(30);
        System.out.println("Nivel tras añadir tóner: " + nuevoNivel);

        int impresas = impresora.imprimirPaginas(7);
        System.out.println("Páginas físicas impresas: " + impresas);

        System.out.println("Total páginas impresas: " + impresora.getPaginasImpresas());
    }
}
