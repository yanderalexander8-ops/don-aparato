package app;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    JTextField txtNombre, txtApellido, txtEdad, txtTelefono, txtTipo;
    JTextField txtProd, txtValor, txtCantidad;
    JLabel lblResultado;

    public VentanaPrincipal() {

        setTitle("Don Aparato - Sistema de Compras");
        setSize(650, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 20, 100, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 20, 150, 25);
        add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(30, 60, 100, 25);
        add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(150, 60, 150, 25);
        add(txtApellido);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(30, 100, 100, 25);
        add(lblEdad);

        txtEdad = new JTextField();
        txtEdad.setBounds(150, 100, 150, 25);
        add(txtEdad);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(30, 140, 100, 25);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(150, 140, 150, 25);
        add(txtTelefono);

        JLabel lblTipo = new JLabel("Tipo (A/B/C):");
        lblTipo.setBounds(30, 180, 120, 25);
        add(lblTipo);

        txtTipo = new JTextField();
        txtTipo.setBounds(150, 180, 150, 25);
        add(txtTipo);

        JLabel lblProd = new JLabel("Producto:");
        lblProd.setBounds(350, 20, 100, 25);
        add(lblProd);

        txtProd = new JTextField();
        txtProd.setBounds(450, 20, 140, 25);
        add(txtProd);

        JLabel lblValor = new JLabel("Valor Unit:");
        lblValor.setBounds(350, 60, 100, 25);
        add(lblValor);

        txtValor = new JTextField();
        txtValor.setBounds(450, 60, 140, 25);
        add(txtValor);

        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setBounds(350, 100, 100, 25);
        add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(450, 100, 140, 25);
        add(txtCantidad);

        JButton btnCompra = new JButton("Realizar Compra");
        btnCompra.setBounds(30, 230, 150, 30);
        add(btnCompra);

        JButton btnMostrar = new JButton("Mostrar Datos");
        btnMostrar.setBounds(200, 230, 150, 30);
        add(btnMostrar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(370, 230, 150, 30);
        add(btnLimpiar);

        lblResultado = new JLabel("<html></html>");
        lblResultado.setBounds(30, 280, 600, 200);
        add(lblResultado);

        btnCompra.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {

                    Usuario u = new Usuario(
                        txtNombre.getText(),
                        txtApellido.getText(),
                        Integer.parseInt(txtEdad.getText()),
                        txtTelefono.getText(),
                        txtTipo.getText()
                    );

                    Producto p = new Producto(
                        txtProd.getText(),
                        Double.parseDouble(txtValor.getText()),
                        Integer.parseInt(txtCantidad.getText())
                    );

                    double total = p.calcularTotal();
                    double descuento = Compra.calcularDescuento(total, u.getTipo());
                    double totalFinal = Compra.calcularTotalFinal(total, u.getTipo());

                    lblResultado.setText(
                        Mensajes.generarMensajeCompra(u, p, total, descuento, totalFinal)
                    );

                } catch (Exception ex) {
                    lblResultado.setText("<html><b>Error:</b> Complete todos los campos correctamente.</html>");
                }
            }
        });

        btnMostrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (txtNombre.getText().isEmpty() ||
                    txtApellido.getText().isEmpty() ||
                    txtEdad.getText().isEmpty() ||
                    txtTelefono.getText().isEmpty() ||
                    txtTipo.getText().isEmpty()) {

                    lblResultado.setText("<html><b>Error:</b> Los campos del usuario están vacíos.</html>");
                } else {

                    Usuario u = new Usuario(
                        txtNombre.getText(),
                        txtApellido.getText(),
                        Integer.parseInt(txtEdad.getText()),
                        txtTelefono.getText(),
                        txtTipo.getText()
                    );

                    lblResultado.setText("<html>" + u.getDatos().replace("\n", "<br>") + "</html>");
                }
            }
        });

        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                txtNombre.setText("");
                txtApellido.setText("");
                txtEdad.setText("");
                txtTelefono.setText("");
                txtTipo.setText("");

                txtProd.setText("");
                txtValor.setText("");
                txtCantidad.setText("");

                lblResultado.setText("<html></html>");
            }
        });
    }

    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setVisible(true);
    }
}