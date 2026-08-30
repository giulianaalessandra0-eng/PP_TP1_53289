import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Actividad {

    private int id;
    private String titulo;
    private int cupoMaximo;
    private List<Inscripcion> inscripciones;

    public static final int CUPO_MINIMO = 5;

    public Actividad(int id, String titulo, int cupo) {
        this.id = id;
        this.titulo = titulo;

        if (cupo < CUPO_MINIMO) {
            this.cupoMaximo = CUPO_MINIMO;
        } else {
            this.cupoMaximo = cupo;
        }

        this.inscripciones = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public Inscripcion inscribir(Estudiante estudiante) {
        if (inscripciones.size() >= cupoMaximo) {
            System.out.println("No hay cupos disponibles.");
            return null;
        }

        for (Inscripcion inscripcion : inscripciones) {
            if (inscripcion.getEstudiante().getLegajo().equals(estudiante.getLegajo())) {
                System.out.println("El estudiante ya está inscripto.");
                return null;
            }
        }

        Inscripcion nuevaInscripcion = new Inscripcion(this, estudiante, LocalDate.now(), "REGISTRADA");
        inscripciones.add(nuevaInscripcion);
        return nuevaInscripcion;
    }

    public List<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public void mostrarInscripciones() {
        if (inscripciones.isEmpty()) {
            System.out.println("  Sin estudiantes inscriptos.");
            return;
        }

        System.out.println("  Estudiantes inscriptos:");
        for (Inscripcion inscripcion : inscripciones) {
            Estudiante estudiante =  inscripcion.getEstudiante();

            System.out.println("  - " + estudiante.getNombre()
                            + " | Legajo: " + estudiante.getLegajo()
                            + " | Fecha: " + inscripcion.getFecha()
                            + " | Estado: " + inscripcion.getEstado()
            );
        }
    }
    public void mostrarIdentificacion() {
        System.out.println("ID: " + id + " | Tipo: " + getTipo() + " | Título: " + titulo + " | Cupo Máx: " + cupoMaximo);
    }

    public abstract double calcularCostoMateriales();
    public abstract String getTipo();
}

