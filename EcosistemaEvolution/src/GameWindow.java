import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {

    public ParticlePanel particlePanel;
    public ControlPanel controlPanel;
    public StatsPanel statsPanel;
    public Ecosistema ecosistema;

    public GameWindow() {
        ecosistema = new Ecosistema();

        setTitle("Ecosistema Evolution");
        setSize(Config.WINDOW_WIDTH + 300, Config.WINDOW_HEIGHT + 80);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        particlePanel = new ParticlePanel(ecosistema);
        controlPanel = new ControlPanel(ecosistema, particlePanel);
        statsPanel = new StatsPanel(ecosistema);

        add(particlePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
        add(statsPanel, BorderLayout.SOUTH);

        javax.swing.Timer timer = new javax.swing.Timer(Config.FRAME_MS, e -> {
            particlePanel.repaint();
            statsPanel.repaint();
        });

        timer.start();

        setVisible(true);
    }
}
