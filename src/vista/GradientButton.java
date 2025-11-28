package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import util.ColorScheme;

public class GradientButton extends JButton {
    private boolean isHovered = false;

    public GradientButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(ColorScheme.BUTTON_TEXT);
        setFont(new Font("Arial", Font.BOLD, 14));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        Color startColor = isHovered ? ColorScheme.BUTTON_HOVER_START : ColorScheme.BUTTON_START;
        Color endColor = isHovered ? ColorScheme.BUTTON_HOVER_END : ColorScheme.BUTTON_END;

        GradientPaint gradient = new GradientPaint(
                0, 0, startColor,
                0, height, endColor);
        g2d.setPaint(gradient);
        g2d.fillRoundRect(0, 0, width, height, 10, 10);

        g2d.dispose();

        super.paintComponent(g);
    }
}
