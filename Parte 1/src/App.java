public class App {
    public static void main(String[] args) throws Exception {
        try {
            int numero = Integer.parseInt("abc");
        } catch (NumberFormatException e) {

            System.out.println("Mensaje: " + e.getMessage());

            System.out.println("Tipo: " + e.getClass().getName());
        }
    }
}
