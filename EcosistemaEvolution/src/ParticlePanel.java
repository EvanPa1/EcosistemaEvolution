import javax.swing.*;
import java.awt.*;

public class ParticlePanel extends JPanel {

    public Ecosistema ecosistema;
    public boolean simulacionActiva = false;

    public ParticlePanel(Ecosistema eco) {
        this.ecosistema = eco;
        setPreferredSize(new Dimension(Config.WINDOW_WIDTH, Config.WINDOW_HEIGHT));
        setBackground(Color.black);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (simulacionActiva) ecosistema.ciclo();

        Graphics2D g2 = (Graphics2D) g;

        for (Particle p : ecosistema.sistema.particulas) {
            p.dibujar(g2);
        }
    }

    public void iniciarSimulacion() {
        simulacionActiva = true;
    }

    public void pausarSimulacion() {
        simulacionActiva = false;
    }

    public void simularCiclos(int n) {
        for (int i = 0; i < n; i++) ecosistema.ciclo();
        repaint();
    }
}
