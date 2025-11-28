package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import modelo.Usuario;
import modelo.Ingreso;
import modelo.Gasto;
import dao.IngresoDAO;
import dao.GastoDAO;
import vista.IngresosFrame;
import vista.GastosFrame;
import vista.LoginFrame;
import vista.RecomendacionesFrame;
import util.ColorScheme;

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
        setTitle("Monely Wallet - " + usuario.getNombreUsuario());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelPrincipal.setBackground(ColorScheme.PANEL_BACKGROUND);

        // panel superior con logo e info del usuario
        JPanel panelSuperior = new JPanel(new BorderLayout(15, 0));
        panelSuperior.setBackground(ColorScheme.PANEL_BACKGROUND);
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // panel izquierdo con logo y nombre de la app
        JPanel panelLogo = new JPanel(new BorderLayout(10, 5));
        panelLogo.setBackground(ColorScheme.PANEL_BACKGROUND);
        LogoPanel logoPanel = new LogoPanel();
        logoPanel.setPreferredSize(new Dimension(80, 80));
        panelLogo.add(logoPanel, BorderLayout.WEST);

        JLabel lblAppName = new JLabel("MONELY WALLET");
        lblAppName.setFont(new Font("Arial", Font.BOLD, 20));
        lblAppName.setForeground(ColorScheme.TEXT_PRIMARY);
        panelLogo.add(lblAppName, BorderLayout.CENTER);

        JLabel lblBienvenida = new JLabel("Bienvenido, " + usuario.getNombreUsuario());
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        lblBienvenida.setForeground(ColorScheme.TEXT_SECONDARY);
        panelSuperior.add(panelLogo, BorderLayout.WEST);
        panelSuperior.add(lblBienvenida, BorderLayout.CENTER);

        JButton btnCerrarSesion = new GradientButton("Cerrar Sesión");
        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });
        panelSuperior.add(btnCerrarSesion, BorderLayout.EAST);

        // panel de resumen
        JPanel panelResumen = new JPanel();
        panelResumen.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER_COLOR, 2),
                "Resumen Financiero",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                ColorScheme.TEXT_PRIMARY));
        panelResumen.setLayout(new BoxLayout(panelResumen, BoxLayout.Y_AXIS));
        panelResumen.setPreferredSize(new Dimension(0, 280));
        panelResumen.setBackground(Color.WHITE);
        panelResumen.setBorder(BorderFactory.createCompoundBorder(
                panelResumen.getBorder(),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        lblResumen = new JLabel();
        lblResumen.setFont(new Font("Arial", Font.PLAIN, 13));
        lblResumen.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelResumen.add(lblResumen);

        // panel de botones
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 8, 8));
        panelBotones.setPreferredSize(new Dimension(0, 200));
        panelBotones.setBackground(ColorScheme.PANEL_BACKGROUND);

        Dimension tamanoBoton = new Dimension(0, 45);

        GradientButton btnIngresos = new GradientButton("Gestión de Ingresos");
        btnIngresos.setPreferredSize(tamanoBoton);
        btnIngresos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirIngresos();
            }
        });

        GradientButton btnGastos = new GradientButton("Gestión de Gastos");
        btnGastos.setPreferredSize(tamanoBoton);
        btnGastos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirGastos();
            }
        });

        GradientButton btnRecomendaciones = new GradientButton("Recomendaciones de Gastos");
        btnRecomendaciones.setPreferredSize(tamanoBoton);
        btnRecomendaciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirRecomendaciones();
            }
        });

        GradientButton btnActualizar = new GradientButton("Actualizar Resumen");
        btnActualizar.setPreferredSize(tamanoBoton);
        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarResumen();
            }
        });

        panelBotones.add(btnIngresos);
        panelBotones.add(btnGastos);
        panelBotones.add(btnRecomendaciones);
        panelBotones.add(btnActualizar);

        // layout principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelResumen, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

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

    private void abrirRecomendaciones() {
        RecomendacionesFrame frameRecomendaciones = new RecomendacionesFrame(usuario);
        frameRecomendaciones.setVisible(true);
    }

    private void actualizarResumen() {
        BigDecimal totalIngresos = ingresoDAO.obtenerTotalIngresos(usuario.getId());
        BigDecimal totalGastos = gastoDAO.obtenerTotalGastos(usuario.getId());
        BigDecimal balance = totalIngresos.subtract(totalGastos);

        DecimalFormat formato = new DecimalFormat("#,##0.00");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // obtener ultimos 3 ingresos
        List<Ingreso> ingresos = ingresoDAO.obtenerIngresosPorUsuario(usuario.getId());
        List<Gasto> gastos = gastoDAO.obtenerGastosPorUsuario(usuario.getId());

        StringBuilder resumen = new StringBuilder();
        resumen.append("<html>");
        resumen.append("<b>Total de Ingresos:</b> $").append(formato.format(totalIngresos)).append("<br>");
        resumen.append("<b>Total de Gastos:</b> $").append(formato.format(totalGastos)).append("<br>");
        resumen.append("<b>Balance:</b> $").append(formato.format(balance)).append("<br><br>");

        // ultimos 3 ingresos
        resumen.append("<b>Últimos Ingresos:</b><br>");
        if (ingresos.isEmpty()) {
            resumen.append("<i>No hay ingresos registrados</i><br>");
        } else {
            int maxIngresos = Math.min(3, ingresos.size());
            for (int i = 0; i < maxIngresos; i++) {
                Ingreso ing = ingresos.get(i);
                resumen.append("• ").append(ing.getMedioIngresoNombre())
                        .append(": $").append(formato.format(ing.getMonto()))
                        .append(" (").append(sdf.format(ing.getFecha())).append(")<br>");
            }
        }

        resumen.append("<br>");

        // ultimos 3 gastos
        resumen.append("<b>Últimos Gastos:</b><br>");
        if (gastos.isEmpty()) {
            resumen.append("<i>No hay gastos registrados</i>");
        } else {
            int maxGastos = Math.min(3, gastos.size());
            for (int i = 0; i < maxGastos; i++) {
                Gasto gas = gastos.get(i);
                resumen.append("• ").append(gas.getMotivoGastoNombre())
                        .append(": $").append(formato.format(gas.getMonto()))
                        .append(" (").append(sdf.format(gas.getFecha())).append(")<br>");
            }
        }

        resumen.append("</html>");

        lblResumen.setText(resumen.toString());

        // cambiar color del balance segun si es positivo o negativo
        if (balance.compareTo(BigDecimal.ZERO) >= 0) {
            lblResumen.setForeground(ColorScheme.DARK_TEAL);
        } else {
            lblResumen.setForeground(new Color(220, 20, 60));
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
