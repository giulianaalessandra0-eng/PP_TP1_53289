import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EventoUniversitario {
    private final String Id;
    private String titulo;
    private double costoBase;
    private boolean gratuito;

    //Relaciones con otras clases
    private Sala sala;
    private List<Actividad> actividades;

    private static int cantidadEvento;

    static {
        cantidadEvento = 0;
    }


    public EventoUniversitario(String id, String nombre, double costoBase, boolean esGratuito) {
        this.Id = id;
        setTitulo(nombre);

        this.gratuito = esGratuito;
        if (gratuito) {
            this.costoBase = 0;
        } else {
            this.costoBase = costoBase;
        }
        cantidadEvento++;
        actividades = new ArrayList<>();
    }

    private void setTitulo(String nombre) {
        if (nombre != null && !nombre.isBlank()){
            this.titulo = nombre;
        }
    }

    public EventoUniversitario(EventoUniversitario copiaEvento) {
        this(
                copiaEvento.Id + "-COPIA",
                copiaEvento.titulo,
                copiaEvento.costoBase,
                copiaEvento.gratuito
                );
    }

    public double calcularCostoEstimado() {
        return gratuito ? 0 : costoBase *1.21;
    }
    // Asigna una sala al evento
    public void asignarSala(Sala sala) {
        this.sala = sala;
    }

    public Sala getSala() {
        return sala;
    }

    // Crea una actividad y la agrega al evento
    public void crearCharla(int id, String titulo, int cupo, String disertante) {
        Actividad charla = new Charla(id, titulo, cupo, disertante);
        actividades.add(charla);
    }

    public void crearTaller(int id, String titulo, int cupo, boolean requiereNotebook) {
        Actividad taller = new Taller(id, titulo, cupo, requiereNotebook);
        actividades.add(taller);
    }

    public List<Actividad> getActividades() {
        return Collections.unmodifiableList(actividades);
    }

    public void mostrarDatos() {
        System.out.println("\n==========================================");
        System.out.println("EVENTO UNIVERSITARIO: " + Id + " - " + titulo);
        System.out.println("Gratuito: " + (gratuito ? "Sí" : "No"));
        System.out.println("Costo Estimado con Impuestos (+21%): $" + calcularCostoEstimado());

        if (sala != null) {
            System.out.println("Sala: " + sala.getNombre() + " (ID: " + sala.getId() + ")");
        } else {
            System.out.println("Sala: Sin asignar");
        }

        System.out.println("\nACTIVIDADES DEL EVENTO:");
        if (actividades.isEmpty()) {
            System.out.println("  No hay actividades registradas.");
        } else {
            for (Actividad act : actividades) {
                System.out.print("  * ");
                act.mostrarIdentificacion(); // Llamada polimórfica (Req. Ejercicio 3)
                act.mostrarInscripciones();  // Muestra los estudiantes inscriptos en esta actividad
                System.out.println();
            }
        }
        System.out.println("==========================================");
    }

    public static int getCantidadEvento() {
        return cantidadEvento;
    }
}

