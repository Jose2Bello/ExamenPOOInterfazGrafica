import java.awt.*;

/**
 * Panel con un borde doble redondeado y margen interno.
 *
 * Para cambiar el estilo basta con ajustar:
 *   - el color del borde exterior,
 *   - el color de la linea interior,
 *   - el grosor (BasicStroke) y el radio de las esquinas,
 *   - el margen interno que devuelve getInsets().
 */
public class PanelBorde extends Panel {

    private static final Color EXTERIOR = new Color(45, 45, 45);
    private static final Color INTERIOR = new Color(190, 190, 190);
    private static final int RADIO = 14;
    private static final int MARGEN = 12;

    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Borde exterior
        g2.setColor(EXTERIOR);
        g2.setStroke(new BasicStroke(2f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, RADIO, RADIO);

        // Linea interior
        g2.setColor(INTERIOR);
        g2.setStroke(new BasicStroke(1f));
        g2.drawRoundRect(5, 5, getWidth() - 11, getHeight() - 11,
                RADIO - 4, RADIO - 4);
    }

    /** Margen interno para que el contenido no toque el borde. */
    public Insets getInsets() {
        return new Insets(MARGEN, MARGEN, MARGEN, MARGEN);
    }
}
