package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractAction;
import javax.swing.KeyStroke;
import java.math.BigDecimal;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import modelo.Usuario;
import modelo.Ingreso;
import dao.IngresoDAO;
import util.ColorScheme;

public class IngresosFrame extends JFrame {
    private Usuario usuario;
    private IngresoDAO ingresoDAO;
    private JTable tablaIngresos;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> comboMedios;
    private JTextField txtMonto;
    private JTextArea txtDescripcion;
    private JTextField txtFecha;
    private JLabel lblTotal;

    public IngresosFrame(Usuario usuario) {
        this.usuario = usuario;
        this.ingresoDAO = new IngresoDAO();
        inicializarComponentes();
        cargarIngresos();
    }

    private void inicializarComponentes() {
        setTitle("Monely Wallet - Gestión de Ingresos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelPrincipal.setBackground(ColorScheme.PANEL_BACKGROUND);

        // panel de formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER_COLOR, 2),
                "Nuevo Ingreso",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                ColorScheme.TEXT_PRIMARY));
        panelFormulario.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // medio de ingreso
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelFormulario.add(new JLabel("Medio de Ingreso:"), gbc);

        comboMedios = new JComboBox<>();
        List<String> medios = ingresoDAO.obtenerMediosIngreso();
        for (String medio : medios) {
            comboMedios.addItem(medio);
        }
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panelFormulario.add(comboMedios, gbc);

        // monto
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelFormulario.add(new JLabel("Monto:"), gbc);

        txtMonto = new JTextField(15);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panelFormulario.add(txtMonto, gbc);

        // fecha
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"), gbc);

        txtFecha = new JTextField(15);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        txtFecha.setText(sdf.format(new java.util.Date()));
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panelFormulario.add(txtFecha, gbc);

        // descripcion
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        gbc.gridx = 0;
        gbc.gridy = 3;
        panelFormulario.add(new JLabel("Descripción:"), gbc);

        txtDescripcion = new JTextArea(3, 15);
        txtDescripcion.setLineWrap(true);
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        panelFormulario.add(scrollDescripcion, gbc);

        // botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        GradientButton btnAgregar = new GradientButton("Agregar Ingreso");
        GradientButton btnEliminar = new GradientButton("Eliminar Seleccionado");

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarIngreso();
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarIngreso();
            }
        });

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weighty = 0;
        panelFormulario.add(panelBotones, gbc);

        // total
        lblTotal = new JLabel("Total: $0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal.setForeground(ColorScheme.TEXT_PRIMARY);
        gbc.gridy = 5;
        panelFormulario.add(lblTotal, gbc);

        // tabla de ingresos
        String[] columnas = { "ID", "Medio", "Monto", "Descripción", "Fecha" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaIngresos = new JTable(modeloTabla);
        tablaIngresos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // menu contextual para eliminar desde la tabla
        JPopupMenu menuContextual = new JPopupMenu();
        JMenuItem menuItemEliminar = new JMenuItem("Eliminar Ingreso Seleccionado");
        menuItemEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarIngreso();
            }
        });
        menuContextual.add(menuItemEliminar);
        tablaIngresos.setComponentPopupMenu(menuContextual);

        // permitir eliminar con la tecla delete
        tablaIngresos.getInputMap(JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT)
                .put(KeyStroke.getKeyStroke("DELETE"), "eliminar");
        tablaIngresos.getActionMap().put("eliminar", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarIngreso();
            }
        });

        JScrollPane scrollTabla = new JScrollPane(tablaIngresos);

        // layout
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelFormulario, scrollTabla);
        splitPane.setDividerLocation(350);
        splitPane.setResizeWeight(0.4);

        panelPrincipal.add(splitPane, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private void agregarIngreso() {
        try {
            String medioStr = (String) comboMedios.getSelectedItem();
            String montoStr = txtMonto.getText().trim();
            String fechaStr = txtFecha.getText().trim();
            String descripcion = txtDescripcion.getText().trim();

            if (montoStr.isEmpty() || fechaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, complete monto y fecha",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            BigDecimal monto = new BigDecimal(montoStr);
            if (monto.compareTo(BigDecimal.ZERO) <= 0) {
                JOptionPane.showMessageDialog(this, "El monto debe ser mayor a cero",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Date fecha = Date.valueOf(fechaStr);
            int medioId = ingresoDAO.obtenerIdMedioIngreso(medioStr);

            Ingreso ingreso = new Ingreso(usuario.getId(), medioId, monto, descripcion, fecha);

            if (ingresoDAO.registrarIngreso(ingreso)) {
                JOptionPane.showMessageDialog(this, "Ingreso registrado exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
                cargarIngresos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar ingreso",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El monto debe ser un número válido",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use YYYY-MM-DD",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarIngreso() {
        int filaSeleccionada = tablaIngresos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione un ingreso para eliminar",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar este ingreso?",
                "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            int idIngreso = (Integer) modeloTabla.getValueAt(filaSeleccionada, 0);
            if (ingresoDAO.eliminarIngreso(idIngreso)) {
                JOptionPane.showMessageDialog(this, "Ingreso eliminado exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarIngresos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar ingreso",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cargarIngresos() {
        modeloTabla.setRowCount(0);
        List<Ingreso> ingresos = ingresoDAO.obtenerIngresosPorUsuario(usuario.getId());
        DecimalFormat formato = new DecimalFormat("#,##0.00");

        for (Ingreso ingreso : ingresos) {
            Object[] fila = {
                    ingreso.getId(),
                    ingreso.getMedioIngresoNombre(),
                    "$" + formato.format(ingreso.getMonto()),
                    ingreso.getDescripcion() != null ? ingreso.getDescripcion() : "",
                    ingreso.getFecha()
            };
            modeloTabla.addRow(fila);
        }

        BigDecimal total = ingresoDAO.obtenerTotalIngresos(usuario.getId());
        lblTotal.setText("Total: $" + formato.format(total));
    }

    private void limpiarFormulario() {
        txtMonto.setText("");
        txtDescripcion.setText("");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        txtFecha.setText(sdf.format(new java.util.Date()));
    }
}
