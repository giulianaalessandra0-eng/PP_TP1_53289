public class Charla extends Actividad {
    private String disertante;

    public Charla(int id, String titulo, int cupo, String disertante) {
        super(id, titulo, cupo);
        this.disertante = disertante;
    }

    @Override
    public double calcularCostoMateriales() {
        return 0.0; // Las charlas son gratuitas
    }

    @Override
    public String getTipo() {
        return "Charla";
    }

    @Override
    public void mostrarIdentificacion() {
        System.out.println("ID: " + getId() + " | Tipo: Charla | Título: " + getTitulo()
                + " | Disertante: " + disertante
                + " | Costo Actividad: $" + calcularCostoMateriales());
    }
}