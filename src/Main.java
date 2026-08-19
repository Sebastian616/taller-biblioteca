public class Main {

    public static void main(String[] args) {

        Libro libro = new Libro(
                "L001",
                "El Principito",
                1943,
                true,
                "Antoine de Saint-Exupéry"
        );

        Revista revista = new Revista(
                "R001",
                "National Geographic",
                2026,
                true,
                150,
                "Ciencias"
        );

        libro.mostrarInfo();
        revista.mostrarInfo();
    }
}