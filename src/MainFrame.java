import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;

public class MainFrame extends JFrame {
    private Usuario usuario;
    private IngresoDAO ingresoDAO;
    private GastoDAO gastoDAO;
    private JLabel lblResumen;
    
    public MainFrame(Usuario usuario) {
        this.usuario = usuario;
        this.ingresoDAO = new IngresoDAO();
        this.gastoDAO = new GastoDAO();
        inicializarComponentes();
        actualizarResumen();
    }
    
    private void inicializarComponentes() {
        setTitle("Gestión de Finanzas - " + usuario.getNombreUsuario());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panel superior con información del usuario
        JPanel panelSuperior = new JPanel(new BorderLayout());
        JLabel lblBienvenida = new JLabel("Bienvenido, " + usuario.getNombreUsuario());
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        panelSuperior.add(lblBienvenida, BorderLayout.WEST);
        
        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
        panelSuperior.add(btnCerrarSesion, BorderLayout.EAST);
        
        // Panel de resumen
        JPanel panelResumen = new JPanel();
        panelResumen.setBorder(BorderFactory.createTitledBorder("Resumen Financiero"));
        panelResumen.setLayout(new BoxLayout(panelResumen, BoxLayout.Y_AXIS));
        panelResumen.setPreferredSize(new Dimension(0, 150));
        
        lblResumen = new JLabel();
        lblResumen.setFont(new Font("Arial", Font.PLAIN, 14));
        lblResumen.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelResumen.add(lblResumen);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));
        
        JButton btnIngresos = new JButton("Gestión de Ingresos");
        btnIngresos.setFont(new Font("Arial", Font.BOLD, 16));
        btnIngresos.setPreferredSize(new Dimension(0, 80));
        btnIngresos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirIngresos();
            }
        });
        
        JButton btnGastos = new JButton("Gestión de Gastos");
        btnGastos.setFont(new Font("Arial", Font.BOLD, 16));
        btnGastos.setPreferredSize(new Dimension(0, 80));
        btnGastos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirGastos();
            }
        });
        
        JButton btnActualizar = new JButton("Actualizar Resumen");
        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarResumen();
            }
        });
        
        panelBotones.add(btnIngresos);
        panelBotones.add(btnGastos);
        
        // Layout principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelResumen, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        panelPrincipal.add(btnActualizar, BorderLayout.EAST);
        
        add(panelPrincipal);
    }
    
    private void abrirIngresos() {
        IngresosFrame frameIngresos = new IngresosFrame(usuario);
        frameIngresos.setVisible(true);
        frameIngresos.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                actualizarResumen();
            }
        });
    }
    
    private void abrirGastos() {
        GastosFrame frameGastos = new GastosFrame(usuario);
        frameGastos.setVisible(true);
        frameGastos.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent windowEvent) {
                actualizarResumen();
            }
        });
    }
    
    private void actualizarResumen() {
        BigDecimal totalIngresos = ingresoDAO.obtenerTotalIngresos(usuario.getId());
        BigDecimal totalGastos = gastoDAO.obtenerTotalGastos(usuario.getId());
        BigDecimal balance = totalIngresos.subtract(totalGastos);
        
        String resumen = String.format(
            "<html>" +
            "<b>Total de Ingresos:</b> $%s<br>" +
            "<b>Total de Gastos:</b> $%s<br>" +
            "<b>Balance:</b> $%s" +
            "</html>",
            totalIngresos,
            totalGastos,
            balance
        );
        
        lblResumen.setText(resumen);
        
        // Cambiar color del balance según si es positivo o negativo
        if (balance.compareTo(BigDecimal.ZERO) >= 0) {
            lblResumen.setForeground(new Color(0, 128, 0)); // Verde
        } else {
            lblResumen.setForeground(new Color(255, 0, 0)); // Rojo
        }
    }
    
    private void cerrarSesion() {
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de cerrar sesión?", 
            "Cerrar Sesión", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }
}

