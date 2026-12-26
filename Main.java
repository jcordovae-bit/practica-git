public class Main {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante();

        estudiante.nombre = "Jakeline";
        estudiante.apellido = "Cordova";
        estudiante.cedula = 1234567890;
        estudiante.carrera = "Tecnologias de la Informacion";

        estudiante.mostrarInformacion();
    }
}