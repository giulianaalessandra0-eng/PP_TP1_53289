public class Taller extends Actividad {
    private final boolean requiereNotebook;

    public Taller(int id, String titulo, int cupo, boolean requiereNotebook) {
        super(id, titulo, cupo);
        this.requiereNotebook = requiereNotebook;
    }

    @Override
    public double calcularCostoMateriales() {
        return requiereNotebook ? 5000.0 : 2000.0;
    }

    @Override
    public String getTipo() {
        return "Taller";
    }

    @Override
    public void mostrarIdentificacion() {
        System.out.println("ID: " + getId() + " | Tipo: Taller | Título: " + getTitulo()
                + " | Requiere Notebook: " + (requiereNotebook ? "Sí" : "No")
                + " | Costo Actividad: $" + calcularCostoMateriales());
    }
}
