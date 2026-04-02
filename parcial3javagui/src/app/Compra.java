package app;

public class Compra {

    public static double calcularDescuento(double total, String tipo) {
        double porcentaje = Descuento.obtenerDescuento(tipo);
        return total * porcentaje;
    }

    public static double calcularTotalFinal(double total, String tipo) {
        return total - calcularDescuento(total, tipo);
    }
}