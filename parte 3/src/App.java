public class App {
    public static void main(String[] args) throws Exception {
        CuentaBancaria cuenta = new CuentaBancaria(100);

        try {
            cuenta.retirar(150);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
