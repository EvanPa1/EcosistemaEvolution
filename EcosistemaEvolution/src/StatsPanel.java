import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class StatsPanel extends JPanel {

    private Ecosistema ecosistema;

    public StatsPanel(Ecosistema eco) {
        this.ecosistema = eco;
        setPreferredSize(new Dimension(Config.WINDOW_WIDTH, 140));
        setBackground(new Color(25, 25, 25));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (ecosistema.historialPlantas.isEmpty()) return;
        if (ecosistema.historialPorEspecie.isEmpty()) return;
        if (ecosistema.historialPorEspecie.get(0).isEmpty()) return;
        
        Map<Especie, Integer> pobl = ecosistema.poblaciones();

        Graphics2D g2 = (Graphics2D) g;
        int width = getWidth();
        int height = getHeight();

        int barraAncho = 40;
        int x = 20;

        for (Especie e : ecosistema.especies) {
            int valor = pobl.getOrDefault(e, 0);
            int barHeight = (int) MathUtil.mapRange(valor, 0, 200, 0, height - 50);
            barHeight = Math.max(0, barHeight);

            g2.setColor(e.color);
            g2.fillRect(x, height - barHeight - 5, barraAncho, barHeight);

            g2.setColor(Color.white);
            g2.drawString(e.nombre + ": " + valor, x, height - barHeight - 10);

            x += barraAncho + 20;
        }

        int x0 = 150;
        int y0 = 20;
        int w = width - 200;
        int h = height - 30;

        int puntos = ecosistema.historialPorEspecie.size() == 0 ? 0 :
                     ecosistema.historialPorEspecie.get(0).size();

        if (puntos < 2) return;

        g2.setColor(Color.gray);
        g2.drawRect(x0, y0, w, h);

        for (int i = 0; i < ecosistema.especies.size(); i++) {
            java.util.List<Integer> hist = ecosistema.historialPorEspecie.get(i);
            g2.setColor(ecosistema.especies.get(i).color);

            for (int t = 1; t < hist.size(); t++) {
                int x1 = x0 + (int) ((t - 1) * (w * 1.0 / hist.size()));
                int y1 = y0 + h - (int) MathUtil.mapRange(hist.get(t - 1), 0, 200, 0, h);

                int x2 = x0 + (int) (t * (w * 1.0 / hist.size()));
                int y2 = y0 + h - (int) MathUtil.mapRange(hist.get(t), 0, 200, 0, h);

                g2.drawLine(x1, y1, x2, y2);
            }
        }
    }
}
