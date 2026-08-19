public class Main {

    public static void main(String[] args) {

        Libro libro = new Libro(
                "L1",
                "El Principito",
                1943,
                true,
                "Antoine de Saint-Exupéry"
        );

        Revista revista = new Revista(
                "R1",
                "National Geographic",
                2026,
                true,
                150,
                "Ciencias"
        );

        SistemaBiblioteca biblioteca = new SistemaBiblioteca();

        biblioteca.registrarMaterial(libro);
        biblioteca.registrarMaterial(revista);

        biblioteca.mostrarCatalogo();
    }
}