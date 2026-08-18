public class Material {
    private String codigo;
    private String titulo;
    private int anio;
    private boolean disponible;

    public Material(String codigo, boolean disponible, String titulo, int anio) {
        this.codigo = codigo;
        this.disponible = disponible;
        this.titulo = titulo;
        this.anio = anio;
    }
}

