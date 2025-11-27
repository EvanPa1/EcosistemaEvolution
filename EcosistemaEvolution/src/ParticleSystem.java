import java.util.*;

public class ParticleSystem {
    public ArrayList<Particle> particulas;
    public Ecosistema eco;
    private Random rnd;

    public ParticleSystem(Ecosistema eco) {
        this.eco = eco;
        this.particulas = new ArrayList<>();
        this.rnd = new Random(Config.RANDOM_SEED);
    }

    public void agregarParticulas(Especie especie, int n) {
        for (int i = 0; i < n; i++) {
            double x = rnd.nextDouble() * Config.WINDOW_WIDTH;
            double y = rnd.nextDouble() * Config.WINDOW_HEIGHT;
            particulas.add(new Particle(x, y, especie));
        }
    }

    public void cicloEcologico() {
        ArrayList<Particle> copia = new ArrayList<>(particulas);
        Set<Particle> marcadasParaEliminar = new HashSet<>();
        ArrayList<Particle> nuevos = new ArrayList<>();

        for (Particle p : copia) {
            try {
                p.mover(copia);
            } catch (Exception ex) {
                System.err.println("Error en mover(): " + ex);
            }
        }

        for (int i = 0; i < copia.size(); i++) {
            Particle a = copia.get(i);
            if (marcadasParaEliminar.contains(a)) continue;
            for (int j = i + 1; j < copia.size(); j++) {
                Particle b = copia.get(j);
                if (marcadasParaEliminar.contains(b)) continue;

                try {
                    boolean aComioB = a.interactuar(b);
                    boolean bComioA = false;
                    if (!aComioB) bComioA = b.interactuar(a);

                    if (aComioB) {
                        marcadasParaEliminar.add(b);

                    } else if (bComioA) {
                        marcadasParaEliminar.add(a);
                        break;
                    }
                } catch (Exception ex) {
                    System.err.println("Error en interactuar(): " + ex);
                }
            }
        }

        for (Particle p : copia) {
            try {
                Particle hijo = p.intentarReproducirse();
                if (hijo != null) {

                    if (hijo.x < 0) hijo.x = 0;
                    if (hijo.y < 0) hijo.y = 0;
                    if (hijo.x > Config.WINDOW_WIDTH) hijo.x = Config.WINDOW_WIDTH;
                    if (hijo.y > Config.WINDOW_HEIGHT) hijo.y = Config.WINDOW_HEIGHT;
                    nuevos.add(hijo);
                }
                if (hijo != null && Config.DEBUG) {
                    System.out.println("NACE hijo de especie: " + p.especie.nombre);
                }

            } catch (Exception ex) {
                System.err.println("Error en reproducirse: " + ex);
            }
        }


        for (Particle p : copia) {
            try {
                p.cicloEnergia();
                if (!p.estaVivo()) marcadasParaEliminar.add(p);
            } catch (Exception ex) {
                System.err.println("Error en cicloEnergia(): " + ex);
            }
        }
        ArrayList<Particle> siguiente = new ArrayList<>();
        for (Particle p : copia) {
            if (!marcadasParaEliminar.contains(p)) siguiente.add(p);
        }

        if (!nuevos.isEmpty()) siguiente.addAll(nuevos);
        particulas = siguiente;

        if (isDebug()) {
            Map<Especie, Integer> conteo = contarPorEspecie();
            System.out.println("Ciclo " + eco.ciclosTotales + " | total=" + particulas.size() + " | counts:");
            for (Especie e : eco.especies) {
                System.out.println("  " + e.nombre + ": " + conteo.getOrDefault(e, 0));
            }
        }
        
    }

    public Map<Especie, Integer> contarPorEspecie() {
        Map<Especie, Integer> mapa = new HashMap<>();
        for (Especie e : eco.especies) mapa.put(e, 0);
        for (Particle p : particulas) {
            mapa.put(p.especie, mapa.getOrDefault(p.especie, 0) + 1);
        }
        return mapa;
    }

    private boolean isDebug() {
        try {
            java.lang.reflect.Field f = Config.class.getDeclaredField("DEBUG");
            f.setAccessible(true);
            return f.getBoolean(null);
        } catch (Exception ignored) {
        }
        return false;
    }
}
