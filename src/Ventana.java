import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class Ventana extends JFrame {
    private InventarioProductos inventario;
    private JTabbedPane tabbedPane;
    private JList<Producto> listaJList1;
    private DefaultListModel<Producto> modeloLista1;
    private JTextField txtNombre;
    private JSpinner spinnerId;
    private JTextField txtPrecio;
    private JButton btnAgregar;
    private JList<Producto> listaJList2;
    private DefaultListModel<Producto> modeloLista2;
    private JButton btnOrdenarPrecio;
    private JButton btnBuscarId;
    private JButton btnBuscarNombre;
    private JTextField txtBusquedaId;
    private JTextField txtBusquedaNombre;
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JButton agregarProductoButton;
    private JSpinner spinner1;
    private JButton ordenarPorPrecioButton;
    private JTextField textField1;
    private JTextField textField2;
    private JButton buscarPorIDBinariaButton;
    private JButton buscarPorNombreButton;

    public Ventana() {
        inventario = new InventarioProductos();
        setTitle("Evaluación Programación III - Inventario");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar la ventana
        tabbedPane = new JTabbedPane();
        JPanel tab1 = crearTab1AgregarListar();
        JPanel tab2 = crearTab2OrdenarBuscar();
        tabbedPane.addTab("Agregar y Listar", tab1);
        tabbedPane.addTab("Ordenar y Buscar", tab2);
        add(tabbedPane);
        tabbedPane.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                if (tabbedPane.getSelectedIndex() == 0) {
                    actualizarJList(modeloLista1, inventario.getLista());
                }
                if (tabbedPane.getSelectedIndex() == 1) {
                    actualizarJList(modeloLista2, inventario.getLista());
                }
            }
        });
        setVisible(true);
    }
    private JPanel crearTab1AgregarListar() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 5, 5));
        modeloLista1 = new DefaultListModel<>();
        listaJList1 = new JList<>(modeloLista1);
        JScrollPane scrollPane1 = new JScrollPane(listaJList1);
        txtNombre = new JTextField(15);
        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(106, 106, 999, 1);
        spinnerId = new JSpinner(spinnerModel);
        txtPrecio = new JTextField(15);
        btnAgregar = new JButton("Agregar Producto");
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(txtNombre);
        panelFormulario.add(new JLabel("ID (Spinner):"));
        panelFormulario.add(spinnerId);
        panelFormulario.add(new JLabel("Precio:"));
        panelFormulario.add(txtPrecio);
        panelFormulario.add(new JLabel(""));
        panelFormulario.add(btnAgregar);
        btnAgregar.addActionListener(e -> {
            try {
                String nombre = txtNombre.getText();
                int id = (Integer) spinnerId.getValue();
                double precio = Double.parseDouble(txtPrecio.getText());
                Producto nuevoProducto = new Producto(nombre, id, precio);
                String mensaje = inventario.agregarProducto(nuevoProducto);
                JOptionPane.showMessageDialog(this, mensaje);
                if (!mensaje.startsWith("Error")) {
                    actualizarJList(modeloLista1, inventario.getLista());
                    limpiarFormulario(txtNombre, spinnerId, txtPrecio);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: El precio debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(panelFormulario, BorderLayout.NORTH);
        panel.add(scrollPane1, BorderLayout.CENTER);
        actualizarJList(modeloLista1, inventario.getLista());
        return panel;
    }
    private JPanel crearTab2OrdenarBuscar() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel panelBusqueda = new JPanel(new GridLayout(3, 3, 5, 5));
        modeloLista2 = new DefaultListModel<>();
        listaJList2 = new JList<>(modeloLista2);
        JScrollPane scrollPane2 = new JScrollPane(listaJList2);
        btnOrdenarPrecio = new JButton("Ordenar por Precio (Desc)");
        txtBusquedaId = new JTextField(10);
        btnBuscarId = new JButton("Buscar por ID (Binaria)");
        txtBusquedaNombre = new JTextField(10);
        btnBuscarNombre = new JButton("Buscar por Nombre");
        panelBusqueda.add(btnOrdenarPrecio);
        panelBusqueda.add(new JLabel("")); // Espacio
        panelBusqueda.add(new JLabel("")); // Espacio
        panelBusqueda.add(new JLabel("Buscar ID:"));
        panelBusqueda.add(txtBusquedaId);
        panelBusqueda.add(btnBuscarId);
        panelBusqueda.add(new JLabel("Buscar Nombre:"));
        panelBusqueda.add(txtBusquedaNombre);
        panelBusqueda.add(btnBuscarNombre);
        btnOrdenarPrecio.addActionListener(e -> {
            inventario.ordernarPorPrecioDescendente();
            actualizarJList(modeloLista2, inventario.getLista());
            JOptionPane.showMessageDialog(this, "Lista ordenada por precio descendente.");
        });

        btnBuscarId.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtBusquedaId.getText());
                Producto encontrado = inventario.buscarBinaroPorId(id);

                if (encontrado != null) {
                    JOptionPane.showMessageDialog(this, "Producto Encontrado:\n" + encontrado.toString());

                } else {
                    JOptionPane.showMessageDialog(this, "Producto con ID " + id + " no encontrado.", "Resultado de Búsqueda", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Error: El ID debe ser un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBuscarNombre.addActionListener(e -> {
            String nombre = txtBusquedaNombre.getText();
            Producto encontrado = inventario.buscarPorNombre(nombre);

            if (encontrado != null) {
                JOptionPane.showMessageDialog(this, "Producto Encontrado:\n" + encontrado.toString());
            } else {
                JOptionPane.showMessageDialog(this, "Producto con nombre '" + nombre + "' no encontrado.", "Resultado de Búsqueda", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(scrollPane2, BorderLayout.CENTER);

        return panel;
    }

    private void actualizarJList(DefaultListModel<Producto> modelo, ArrayList<Producto> listaProductos) {
        modelo.clear();
        for (Producto p : listaProductos) {
            modelo.addElement(p);
        }
    }

    private void limpiarFormulario(JTextField nombre, JSpinner id, JTextField precio) {
        nombre.setText("");
        id.setValue(106);
        precio.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ventana();
        });
    }
}