public class App {


      public static void registrarUsuario(String nombre, int edad) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        }

        if (edad < 0) {
            throw new IllegalArgumentException("Edad inválida.");
        }

        System.out.println("Usuario registrado correctamente.");
    }

    public static void main(String[] args) throws Exception {
                registrarUsuario("Juan", 25);

    }
}
