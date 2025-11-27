import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {

    private Ecosistema ecosistema;
    private ParticlePanel particlePanel;

    private JButton btnStart;
    private JButton btnPause;
    private JButton btnSimular;
    private JButton btnAgregarEspecie;
    private JButton btnReiniciar;


    private JTextField campoCiclos;

    public ControlPanel(Ecosistema eco, ParticlePanel panel) {
        this.ecosistema = eco;
        this.particlePanel = panel;

        setLayout(new GridLayout(12, 1, 5, 5));
        setPreferredSize(new Dimension(250, Config.WINDOW_HEIGHT));
        setBackground(new Color(40, 40, 40));

        btnStart = new JButton("Iniciar");
        btnPause = new JButton("Pausar");
        btnSimular = new JButton("Simular N ciclos");
        btnAgregarEspecie = new JButton("Agregar especie");
        btnReiniciar = new JButton("Reiniciar ecosistema");

        campoCiclos = new JTextField("50");

        add(btnStart);
        add(btnPause);
        add(new JLabel("Ciclos a simular:", SwingConstants.CENTER));
        add(campoCiclos);
        add(btnSimular);
        add(btnAgregarEspecie);
        add(btnReiniciar);

        btnStart.addActionListener(e -> particlePanel.iniciarSimulacion());
        btnPause.addActionListener(e -> particlePanel.pausarSimulacion());
        btnSimular.addActionListener(e -> {
            int n = Integer.parseInt(campoCiclos.getText());
            particlePanel.simularCiclos(n);
        });
        btnAgregarEspecie.addActionListener(e -> agregarEspecieDialog());
        btnReiniciar.addActionListener(e -> {
            ecosistema.reiniciar();
            particlePanel.repaint();
        });

    }

    private void agregarEspecieDialog() {
        JTextField nombre = new JTextField();
        String[] tipos = {"planta", "herbivoro", "carnivoro"};
        JComboBox<String> tipo = new JComboBox<>(tipos);

        JTextField cantidad = new JTextField("10");

        JButton colorBtn = new JButton("Elegir color");
        final Color[] colorElegido = {Color.white};

        colorBtn.addActionListener(ev -> {
            Color c = JColorChooser.showDialog(null, "Color de la especie", Color.white);
            if (c != null) colorElegido[0] = c;
        });

        JPanel panel = new JPanel(new GridLayout(6, 1));
        panel.add(new JLabel("Nombre:"));
        panel.add(nombre);
        panel.add(new JLabel("Tipo:"));
        panel.add(tipo);
        panel.add(new JLabel("Cantidad:"));
        panel.add(cantidad);
        panel.add(colorBtn);

        int r = JOptionPane.showConfirmDialog(null, panel, "Agregar nueva especie", JOptionPane.OK_CANCEL_OPTION);

        if (r == JOptionPane.OK_OPTION) {
            String nom = nombre.getText().trim();
            String tip = (String) tipo.getSelectedItem();
            int cant = Integer.parseInt(cantidad.getText());
            Color col = colorElegido[0];

            ecosistema.agregarEspecie(nom, col, tip, cant);
        }
    }
}
