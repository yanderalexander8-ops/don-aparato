package app;

public class Mensajes {

    public static String generarMensajeCompra(
            Usuario u,
            Producto p,
            double total,
            double descuento,
            double totalFinal
    ) {
        return "<html>" +
               "<b>Cliente:</b> " + u.getNombreCompleto() + "<br>" +
               "<b>Tipo:</b> " + u.getTipo() + "<br>" +
               "<b>Producto:</b> " + p.getNombre() + "<br>" +
               "<b>Valor unitario:</b> $" + p.getValorUnitario() + "<br>" +
               "<b>Cantidad:</b> " + p.getCantidad() + "<br><br>" +
               "<b>Total compra:</b> $" + total + "<br>" +
               "<b>Descuento aplicado:</b> $" + descuento + "<br>" +
               "<b>Total final:</b> $" + totalFinal +
               "</html>";
    }
}