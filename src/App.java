import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

///
public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Creacion Estudiantes
        List<Estudiante> estudiantes = new ArrayList<>();

        System.out.println("REGISTRO DE ESTUDIANTES");
        System.out.println("================");
        boolean continuar = true;
        while (continuar) {
            System.out.println("Ingrese el legajo:");
            String legajo = scanner.nextLine();

            System.out.println("Ingrese nombre y apellido:");
            String nombre = scanner.nextLine();
            estudiantes.add(new Estudiante(legajo, nombre));

            System.out.println("Desea agregar otro estudiante? S/N");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            continuar = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
        }
        //Creacion Evento
        System.out.println();
        System.out.println("REGISTRO DEL EVENTO");
        System.out.println("==============");

        System.out.println("Ingrese el id del evento");
        String id = scanner.nextLine();

        System.out.println("Ingrese el titulo para el evento:");
        String titulo = scanner.nextLine();

        System.out.println("Ingrese el costo base:");
        double costoBase = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("¿El evento es gratuito? S/N: ");
        String respGrat = scanner.nextLine().trim().toLowerCase();
        boolean esGratuito = respGrat.equals("s") || respGrat.equals("si") || respGrat.equals("sí");
        EventoUniversitario evento = new EventoUniversitario(
                "EVT-" + id,
                titulo,
                costoBase,
                esGratuito
        );

        // Asignar sala
        System.out.println();
        System.out.println("ASIGNACIÓN DE SALA");
        System.out.println("==================");

        System.out.print("Ingrese el nombre de la sala: ");
        String nombreSala = scanner.nextLine();

        Sala sala = new Sala(1, nombreSala);
        evento.asignarSala(sala);

        //Crear actividades
        System.out.println();
        System.out.println("CREACIÓN DE ACTIVIDADES");
        System.out.println("=======================");

        int idActividad = 1;
        continuar = true;

        while (continuar) {
            System.out.print("Seleccione tipo (1: Charla, 2: Taller): ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Ingrese el título de la actividad: ");
            String tituloActividad = scanner.nextLine();

            System.out.print("Ingrese el cupo máximo: ");
            int cupo = scanner.nextInt();
            scanner.nextLine();

            if (tipo == 1) {
                System.out.print("Ingrese el nombre del disertante: ");
                String disertante = scanner.nextLine();

                evento.crearCharla(idActividad, tituloActividad, cupo, disertante);
            } else {
                System.out.print("¿Requiere notebook? S/N: ");
                String reqNot = scanner.nextLine().trim().toLowerCase();
                boolean requiereNotebook = reqNot.equals("s") || reqNot.equals("si") || reqNot.equals("sí");
                evento.crearTaller(idActividad, tituloActividad, cupo, requiereNotebook);
            }

            idActividad++;

            System.out.print("¿Desea crear otra actividad? S/N: ");
            String respuesta= scanner.nextLine().trim().toLowerCase();
            continuar = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
        }

        //Inscripciones
        System.out.println();
        System.out.println("INSCRIPCIÓN DE ESTUDIANTES");
        System.out.println("==========================");
        continuar = true;

        while (continuar) {
            System.out.print("Ingrese el legajo del estudiante: ");
            String legajo = scanner.nextLine().trim();

            Estudiante estudianteEncontrado = null;
            for (Estudiante e : estudiantes) {
                if (e.getLegajo().equalsIgnoreCase(legajo)) {
                    estudianteEncontrado = e;
                    break;
                }
            }

            if (estudianteEncontrado == null) {
                System.out.println("-> No se encontró ningún estudiante con legajo: " + legajo);
            } else {
                System.out.print("Ingrese el nombre de la actividad: ");
                String nombreAct = scanner.nextLine().trim().toLowerCase();

                Actividad actividadEncontrada = null;
                for (Actividad act : evento.getActividades()) {
                    if (act.getTitulo().toLowerCase().contains(nombreAct)) {
                        actividadEncontrada = act;
                        break;
                    }
                }

                if (actividadEncontrada == null) {
                    System.out.println("-> No existe esa actividad.");
                } else {
                    actividadEncontrada.inscribir(estudianteEncontrado);
                    System.out.println("-> ¡Estudiante inscrito con éxito!");
                }
            }

            System.out.print("¿Desea realizar otra inscripción? S/N: ");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            continuar = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
        }

        // Mostrar datos e informe FINAL
        evento.mostrarDatos();

        System.out.println("Cantidad total de eventos creados: " + EventoUniversitario.getCantidadEvento());

        scanner.close(); // Se cierra al final de todo
    }
}






