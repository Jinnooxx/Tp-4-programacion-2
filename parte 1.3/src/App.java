public class App {
    public static void main(String[] args) throws Exception {
        String entrada = "0"; 

        try {
            int numero = Integer.parseInt(entrada);
            int resultado = 100 / numero;

            System.out.println("Resultado: " + resultado);

        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de cálculo o conversión");
        }
    }
}
