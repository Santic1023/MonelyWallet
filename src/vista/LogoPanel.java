package vista;

import javax.swing.*;
import java.awt.*;

public class LogoPanel extends JPanel {

    private static final Color DARK_TEAL = new Color(0, 100, 100);
    private static final Color LIGHT_LIME = new Color(144, 238, 144);

    public LogoPanel() {
        setOpaque(false); // hacer el panel transparente
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        // reducir el padding para que no se corte
        int size = Math.min(width, height) - 10;
        int x = (width - size) / 2;
        int y = (height - size) / 2;

        // dibujar cuadrado redondeado con gradiente
        GradientPaint gradient = new GradientPaint(
                x, y, DARK_TEAL,
                x, y + size, LIGHT_LIME);
        g2d.setPaint(gradient);

        int cornerRadius = size / 5;
        g2d.fillRoundRect(x, y, size, size, cornerRadius, cornerRadius);

        // dibujar grafico de barras (3 barras)
        int barWidth = size / 10;
        int barSpacing = size / 15;
        int baseY = y + size - size / 5;
        int startX = x + size / 5;

        // barra 1 (mas corta)
        int bar1Height = size / 5;
        g2d.setColor(new Color(255, 255, 255, 220));
        g2d.fillRect(startX, baseY - bar1Height, barWidth, bar1Height);

        // barra 2 (mediana)
        int bar2Height = size / 3;
        g2d.fillRect(startX + barWidth + barSpacing, baseY - bar2Height, barWidth, bar2Height);

        // barra 3 (mas alta)
        int bar3Height = size / 2;
        g2d.fillRect(startX + 2 * (barWidth + barSpacing), baseY - bar3Height, barWidth, bar3Height);

        // dibujar flecha hacia arriba - asegurar que no se corte
        int strokeWidth = Math.max(2, size / 25);
        g2d.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.setColor(Color.WHITE);
        int arrowStartX = startX + barWidth / 2;
        int arrowStartY = baseY;
        int arrowEndX = startX + 2 * (barWidth + barSpacing) + barWidth + barWidth / 2;
        int arrowEndY = y + size / 5;

        // asegurar que la flecha no se salga del area
        arrowEndX = Math.min(arrowEndX, x + size - size / 10);
        arrowEndY = Math.max(arrowEndY, y + size / 8);

        // dibujar linea de la flecha
        g2d.drawLine(arrowStartX, arrowStartY, arrowEndX, arrowEndY);

        // dibujar punta de la flecha - mas grande y visible
        int arrowSize = Math.max(4, size / 12);
        int[] arrowX = {arrowEndX, arrowEndX - arrowSize, arrowEndX - arrowSize / 2};
        int[] arrowY = {arrowEndY, arrowEndY - arrowSize / 2, arrowEndY + arrowSize / 2};
        g2d.fillPolygon(arrowX, arrowY, 3);

        // dibujar signo de dolar - asegurar que no se corte
        int fontSize = Math.max(12, size / 4);
        g2d.setFont(new Font("Arial", Font.BOLD, fontSize));
        g2d.setColor(Color.WHITE);
        FontMetrics fm = g2d.getFontMetrics();
        String dollarSign = "$";
        int dollarX = Math.min(arrowEndX + size / 12, x + size - fontSize);
        int dollarY = arrowEndY + fm.getAscent() / 3;
        // asegurar que el signo de dolar no se salga
        if (dollarX + fm.stringWidth(dollarSign) > x + size) {
            dollarX = x + size - fm.stringWidth(dollarSign) - 2;
        }
        g2d.drawString(dollarSign, dollarX, dollarY);

        g2d.dispose();
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(100, 100);
    }
}
