package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import modelo.Usuario;
import dao.IngresoDAO;
import dao.GastoDAO;
import util.ColorScheme;

public class RecomendacionesFrame extends JFrame {
    private Usuario usuario;
    private IngresoDAO ingresoDAO;
    private GastoDAO gastoDAO;
    private JLabel lblRecomendaciones;
    private JButton btnActualizar;

    public RecomendacionesFrame(Usuario usuario) {
        this.usuario = usuario;
        this.ingresoDAO = new IngresoDAO();
        this.gastoDAO = new GastoDAO();
        inicializarComponentes();
        calcularRecomendaciones();
    }

    private void inicializarComponentes() {
        setTitle("Monely Wallet - Recomendaciones de Gastos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelPrincipal.setBackground(ColorScheme.PANEL_BACKGROUND);

        // panel superior con titulo
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(ColorScheme.PANEL_BACKGROUND);
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JLabel lblTitulo = new JLabel("Recomendaciones de Gastos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(ColorScheme.TEXT_PRIMARY);
        panelSuperior.add(lblTitulo, BorderLayout.WEST);

        btnActualizar = new GradientButton("Actualizar");
        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularRecomendaciones();
            }
        });
        panelSuperior.add(btnActualizar, BorderLayout.EAST);

        // panel de recomendaciones
        JPanel panelRecomendaciones = new JPanel();
        panelRecomendaciones.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER_COLOR, 2),
                "Regla 50-30-20",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 18),
                ColorScheme.TEXT_PRIMARY));
        panelRecomendaciones.setLayout(new BoxLayout(panelRecomendaciones, BoxLayout.Y_AXIS));
        panelRecomendaciones.setBackground(Color.WHITE);
        panelRecomendaciones.setBorder(BorderFactory.createCompoundBorder(
                panelRecomendaciones.getBorder(),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        lblRecomendaciones = new JLabel();
        lblRecomendaciones.setFont(new Font("Arial", Font.PLAIN, 14));
        lblRecomendaciones.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelRecomendaciones.add(lblRecomendaciones);

        JScrollPane scrollPane = new JScrollPane(panelRecomendaciones);
        scrollPane.setBorder(null);
        scrollPane.setBackground(ColorScheme.PANEL_BACKGROUND);

        // panel de informacion
        JPanel panelInfo = new JPanel();
        panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
        panelInfo.setBackground(ColorScheme.PANEL_BACKGROUND);
        panelInfo.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ColorScheme.BORDER_COLOR, 1),
                "Información",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                ColorScheme.TEXT_SECONDARY));

        JLabel lblInfo = new JLabel("<html><div style='text-align: justify; padding: 10px;'>" +
                "La regla 50-30-20 es una guía para distribuir tus ingresos mensuales:<br><br>" +
                "<b>50% - Necesidades Esenciales:</b> Gastos básicos como vivienda, alimentación, transporte, servicios públicos, etc.<br><br>"
                +
                "<b>30% - Gastos Opcionales/Deseos:</b> Entretenimiento, restaurantes, compras no esenciales, hobbies, etc.<br><br>"
                +
                "<b>20% - Ahorro:</b> Dinero destinado a ahorros, inversiones o fondo de emergencia.<br><br>" +
                "Estas recomendaciones se basan en tus ingresos del último mes registrados.</div></html>");
        lblInfo.setFont(new Font("Arial", Font.PLAIN, 12));
        lblInfo.setForeground(ColorScheme.TEXT_SECONDARY);
        panelInfo.add(lblInfo);

        // layout principal
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollPane, panelInfo);
        splitPane.setDividerLocation(400);
        splitPane.setResizeWeight(0.7);
        splitPane.setBorder(null);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(splitPane, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    private void calcularRecomendaciones() {
        BigDecimal ingresosUltimoMes = ingresoDAO.obtenerIngresosUltimoMes(usuario.getId());

        // obtener gastos por categoria del ultimo mes
        BigDecimal gastosNecesidades = gastoDAO.obtenerGastosNecesidadesUltimoMes(usuario.getId());
        BigDecimal gastosDeseos = gastoDAO.obtenerGastosDeseosUltimoMes(usuario.getId());

        DecimalFormat formato = new DecimalFormat("#,##0.00");
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMMM yyyy",
                java.util.Locale.forLanguageTag("es-ES"));
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.MONTH, -1);
        String mesAnterior = sdf.format(cal.getTime());

        // calcular recomendaciones segun la regla 50-30-20
        BigDecimal recomendadoNecesidades = ingresosUltimoMes.multiply(new BigDecimal("0.50"));
        BigDecimal recomendadoDeseos = ingresosUltimoMes.multiply(new BigDecimal("0.30"));
        BigDecimal recomendadoAhorro = ingresosUltimoMes.multiply(new BigDecimal("0.20"));

        // calcular diferencias (recomendado - gastos actuales)
        BigDecimal diferenciaNecesidades = recomendadoNecesidades.subtract(gastosNecesidades);
        BigDecimal diferenciaDeseos = recomendadoDeseos.subtract(gastosDeseos);
        BigDecimal diferenciaAhorro = recomendadoAhorro;

        StringBuilder html = new StringBuilder();
        html.append("<html><div style='padding: 10px;'>");

        if (ingresosUltimoMes.compareTo(BigDecimal.ZERO) == 0) {
            html.append("<p style='color: #666; font-size: 14px;'>" +
                    "No hay ingresos registrados en el último mes. Por favor, registra tus ingresos para obtener recomendaciones personalizadas.</p>");
        } else {
            html.append("<h2 style='color: ").append(toHex(ColorScheme.TEXT_PRIMARY)).append("; margin-top: 0;'>")
                    .append("Basado en tus ingresos del último mes (").append(mesAnterior).append("): $")
                    .append(formato.format(ingresosUltimoMes))
                    .append("</h2>");

            // necesidades esenciales (50%)
            html.append(
                    "<div style='background: #E8F5E9; padding: 15px; margin: 10px 0; border-left: 4px solid #4CAF50; border-radius: 5px;'>");
            html.append("<h3 style='color: #2E7D32; margin-top: 0;'>📋 Necesidades Esenciales (50%)</h3>");
            html.append("<p><b>Recomendado:</b> $").append(formato.format(recomendadoNecesidades)).append("</p>");
            html.append("<p><b>Gastos Actuales:</b> $").append(formato.format(gastosNecesidades))
                    .append(" (Alimentación, Transporte, Servicios Públicos, Salud, Educación)</p>");
            if (diferenciaNecesidades.compareTo(BigDecimal.ZERO) >= 0) {
                html.append("<p style='color: #2E7D32;'><b>✓ Estás dentro del presupuesto recomendado</b></p>");
                html.append("<p style='color: #2E7D32;'>Te quedan $").append(formato.format(diferenciaNecesidades))
                        .append(" disponibles</p>");
            } else {
                html.append("<p style='color: #D32F2F;'><b>⚠ Excedes el presupuesto recomendado por: $")
                        .append(formato.format(diferenciaNecesidades.abs())).append("</b></p>");
            }
            html.append("</div>");

            // gastos opcionales/deseos (30%)
            html.append(
                    "<div style='background: #FFF3E0; padding: 15px; margin: 10px 0; border-left: 4px solid #FF9800; border-radius: 5px;'>");
            html.append("<h3 style='color: #E65100; margin-top: 0;'>🎯 Gastos Opcionales/Deseos (30%)</h3>");
            html.append("<p><b>Recomendado:</b> $").append(formato.format(recomendadoDeseos)).append("</p>");
            html.append("<p><b>Gastos Actuales:</b> $").append(formato.format(gastosDeseos))
                    .append(" (Entretenimiento, Ropa, Otros)</p>");
            if (diferenciaDeseos.compareTo(BigDecimal.ZERO) >= 0) {
                html.append("<p style='color: #2E7D32;'><b>✓ Estás dentro del presupuesto recomendado</b></p>");
                html.append("<p style='color: #2E7D32;'>Te quedan $").append(formato.format(diferenciaDeseos))
                        .append(" disponibles</p>");
            } else {
                html.append("<p style='color: #D32F2F;'><b>⚠ Excedes el presupuesto recomendado por: $")
                        .append(formato.format(diferenciaDeseos.abs())).append("</b></p>");
            }
            html.append("</div>");

            // ahorro (20%)
            html.append(
                    "<div style='background: #E3F2FD; padding: 15px; margin: 10px 0; border-left: 4px solid #2196F3; border-radius: 5px;'>");
            html.append("<h3 style='color: #1565C0; margin-top: 0;'>💰 Ahorro (20%)</h3>");
            html.append("<p><b>Recomendado:</b> $").append(formato.format(recomendadoAhorro)).append("</p>");
            html.append(
                    "<p style='color: #666;'>Este monto debería destinarse a ahorros, inversiones o fondo de emergencia.</p>");
            html.append("</div>");

            // resumen
            html.append(
                    "<div style='background: #F3E5F5; padding: 15px; margin: 10px 0; border-left: 4px solid #9C27B0; border-radius: 5px;'>");
            html.append("<h3 style='color: #6A1B9A; margin-top: 0;'>📊 Resumen del Último Mes</h3>");
            html.append("<table style='width: 100%; border-collapse: collapse;'>");
            html.append("<tr><td style='padding: 5px;'><b>Necesidades:</b></td><td style='padding: 5px;'>$")
                    .append(formato.format(recomendadoNecesidades)).append(" (50%)</td>")
                    .append("<td style='padding: 5px; color: ")
                    .append(gastosNecesidades.compareTo(recomendadoNecesidades) <= 0 ? "#2E7D32" : "#D32F2F")
                    .append(";'>Gastado: $").append(formato.format(gastosNecesidades)).append("</td></tr>");
            html.append("<tr><td style='padding: 5px;'><b>Deseos:</b></td><td style='padding: 5px;'>$")
                    .append(formato.format(recomendadoDeseos)).append(" (30%)</td>")
                    .append("<td style='padding: 5px; color: ")
                    .append(gastosDeseos.compareTo(recomendadoDeseos) <= 0 ? "#2E7D32" : "#D32F2F")
                    .append(";'>Gastado: $").append(formato.format(gastosDeseos)).append("</td></tr>");
            html.append("<tr><td style='padding: 5px;'><b>Ahorro:</b></td><td style='padding: 5px;'>$")
                    .append(formato.format(recomendadoAhorro)).append(" (20%)</td>")
                    .append("<td style='padding: 5px; color: #666;'>Recomendado</td></tr>");
            html.append(
                    "<tr style='border-top: 2px solid #9C27B0;'><td style='padding: 5px;'><b>Total Ingresos:</b></td><td style='padding: 5px;'><b>$")
                    .append(formato.format(ingresosUltimoMes)).append(" (100%)</b></td>")
                    .append("<td style='padding: 5px;'><b>Total Gastado: $")
                    .append(formato.format(gastosNecesidades.add(gastosDeseos))).append("</b></td></tr>");
            html.append("</table>");
            html.append("</div>");
        }

        html.append("</div></html>");

        lblRecomendaciones.setText(html.toString());
    }

    private String toHex(Color color) {
        return String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
    }
}
