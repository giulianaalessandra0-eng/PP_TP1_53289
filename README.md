# PP_TP1_53289
# Sistema de Gestión de Eventos Universitarios - TP1

Trabajo práctico desarrollado en Java para la materia. El sistema permite administrar un evento universitario gestionando las actividades (charlas y talleres), la asignación de salas, los costos de materiales y las inscripciones de los estudiantes.

Se aplicaron los conceptos principales de Programación Orientada a Objetos vista en clase: herencia, clases abstractas, polimorfismo y encapsulamiento.

## Estructura de clases

* App.java: Clase principal con el main y el menú interactivo para probar el programa.
* EventoUniversitario.java: Modula la lógica del evento, el manejo de salas y el cálculo del costo total.
* Actividad.java: Clase madre abstracta con los atributos y métodos compartidos.
* Charla.java: Subclase para las exposiciones teóricas (no tienen costo de materiales).
* Taller.java: Subclase para los talleres prácticos (calcula si suma $5000 o $2000 según el uso de notebook).
* Estudiante.java: Guarda los datos de los alumnos.
* Inscripcion.java: Relaciona a un estudiante con la actividad a la que se anotó.
* Sala.java: Administra el espacio físico y la capacidad.

## POO aplicada

* Herencia y Clases Abstractas: Actividad funciona como clase base abstracta de la cual heredan Charla y Taller.
* Polimorfismo: Se sobrescribió el método calcularCostoMateriales() con @Override en cada subclase para adaptar la lógica de cobro según el tipo de actividad.
* Encapsulamiento: Todos los atributos están definidos como private y se acceden mediante sus getters y setters.

## Cómo ejecutarlo

1. Clonar este repositorio o descargar el código.
2. Abrir el proyecto en IntelliJ IDEA o cualquier IDE de Java (JDK 11 o superior).
3. Ejecutar el archivo App.java desde la carpeta src.

## Capturas y Diagramas 
![Cuadro Ejercicio 4](Imagenes/ejercicio4.png)
![Ejecución del programa](Imagenes/ejecucion.png)

