import java.awt.*;


public class Dialogo extends Dialog {

    public Dialogo(Frame duenio, String titulo, boolean modal) {
        super(duenio, titulo, modal);
    }

    public void processWindowEvent(java.awt.event.WindowEvent evento) {
        if (evento.getID() == java.awt.event.WindowEvent.WINDOW_CLOSING) {
            dispose();
        }
        super.processWindowEvent(evento);
    }
}
