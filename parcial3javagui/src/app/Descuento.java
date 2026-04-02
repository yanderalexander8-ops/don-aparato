package app;

public class Descuento {

    public static double obtenerDescuento(String tipo) {
        switch (tipo.toUpperCase()) {
            case "A": return 0.40;
            case "B": return 0.20;
            case "C": return 0.10;
            default: return 0;
        }
    }
}