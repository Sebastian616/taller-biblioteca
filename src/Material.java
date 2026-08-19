public abstract class Material implements Catalogable {

    private String codigo;
    private String titulo;
    private int cantidad;
    private boolean disponible;

    public Material(String codigo, String titulo, int cantidad, boolean disponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.cantidad = cantidad;
        this.disponible = disponible;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    public abstract String getTipo();

    public void mostrarInfo() {
        System.out.println("[" + getTipo() + "] " + titulo);
    }
}