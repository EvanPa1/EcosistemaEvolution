import java.awt.*;
import java.util.Random;

public class Particle {
    public double x, y;
    public double vx, vy;
    public double energia;
    public int edad;
    public Especie especie;
    public int tamaño;
    public Color color;

    private Random rnd = new Random();

    public Particle(double x, double y, Especie especie) {
        this.x = x;
        this.y = y;
        this.especie = especie;
        this.energia = 80 + rnd.nextDouble() * 40;
        this.edad = 0;
        this.color = especie.color;
        this.tamaño = especie.tamaño;
    }

    public void mover(java.util.List<Particle> todos) {
        double fx = 0, fy = 0;

        if (especie.tipo.equals("planta")) return;

        for (Particle p : todos) {
            if (p == this) continue;
            double dist = MathUtil.distance(x, y, p.x, p.y);
            if (dist == 0) continue;

            double dx = p.x - this.x;
            double dy = p.y - this.y;
            double[] dir = MathUtil.normalize(dx, dy);

            if (dist < Config.REPULSION_RADIUS) {
                fx -= dir[0] * Config.K_REPULSION;
                fy -= dir[1] * Config.K_REPULSION;
            }

            boolean soyCarn = especie.puedeComerHerbivoros;
            boolean soyHerb = especie.puedeComerPlantas;
            boolean pEsPlanta = p.especie.tipo.equals("planta");
            boolean pEsHerb = p.especie.tipo.equals("herbivoro");

            if (soyHerb && pEsPlanta) {
                if (dist < Config.ATTRACTION_RADIUS) {
                    fx += dir[0] * Config.K_ATTRACTION;
                    fy += dir[1] * Config.K_ATTRACTION;
                }
            }

            if (soyCarn && pEsHerb) {
                if (dist < Config.ATTRACTION_RADIUS) {
                    fx += dir[0] * Config.K_ATTRACTION * 1.3;
                    fy += dir[1] * Config.K_ATTRACTION * 1.3;
                }
            }
        }

        vx += fx * Config.TIME_STEP;
        vy += fy * Config.TIME_STEP;

        double speed = Math.sqrt(vx * vx + vy * vy);
        if (speed > Config.MAX_SPEED) {
            vx = (vx / speed) * Config.MAX_SPEED;
            vy = (vy / speed) * Config.MAX_SPEED;
        }

        x += vx;
        y += vy;

        if (x < 0) { x = 0; vx *= -1; }
        if (y < 0) { y = 0; vy *= -1; }
        if (x > Config.WINDOW_WIDTH) { x = Config.WINDOW_WIDTH; vx *= -1; }
        if (y > Config.WINDOW_HEIGHT) { y = Config.WINDOW_HEIGHT; vy *= -1; }
    }

    public boolean interactuar(Particle p) {
        double dist = MathUtil.distance(x, y, p.x, p.y);
        if (dist > Config.EAT_DISTANCE) return false;

        boolean soyHerb = especie.puedeComerPlantas;
        boolean soyCarn = especie.puedeComerHerbivoros;

        if (soyHerb && p.especie.tipo.equals("planta")) {
            energia += Config.EAT_GAIN_HERB;
            p.energia = 0;
            return true;
        }

        if (soyCarn && p.especie.tipo.equals("herbivoro")) {
            energia += Config.EAT_GAIN_CARN;
            p.energia = 0;
            return true;
        }

        return false;
    }

    public Particle intentarReproducirse() {

        if (energia < Config.REPRO_THRESHOLD) return null;

        if (rnd.nextDouble() > especie.probReproduccion) return null;

        double energiaCria = energia * Config.REPRO_COST_FRACTION;
        energia *= (1 - Config.REPRO_COST_FRACTION);

        Particle hijo = new Particle(
                x + rnd.nextDouble() * 10 - 5,
                y + rnd.nextDouble() * 10 - 5,
                especie
        );

        hijo.energia = energiaCria;
        return hijo;
    }

    public void cicloEnergia() {
        edad++;
        energia -= Config.ENERGY_DECAY;

        if (rnd.nextDouble() < Config.BASAL_MORTALITY) energia = 0;
    }

    public boolean estaVivo() {
        return energia > Config.MIN_ENERGY_TO_SURVIVE;
    }

    public void dibujar(Graphics2D g) {
        g.setColor(color);
        g.fillOval((int) (x - tamaño / 2), (int) (y - tamaño / 2), tamaño, tamaño);
    }
}
