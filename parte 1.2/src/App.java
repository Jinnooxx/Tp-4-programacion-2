public class App {

    public static void dividir() {
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: división por cero");
        } finally {
            System.out.println("Limpieza final");
        }
    }

    public static void main(String[] args) throws Exception {
        dividir();
    }
}
