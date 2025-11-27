import java.util.*;

public class Ecosistema {
    public ArrayList<Especie> especies;
    public ParticleSystem sistema;
    public Random rnd;
    public int ciclosTotales = 0;

    public ArrayList<Integer> historialPlantas = new ArrayList<>();
    public ArrayList<Integer> historialHerb = new ArrayList<>();
    public ArrayList<Integer> historialCarn = new ArrayList<>();
    public ArrayList<ArrayList<Integer>> historialPorEspecie = new ArrayList<>();

    public Ecosistema() {
        especies = new ArrayList<>();
        sistema = new ParticleSystem(this);
        rnd = new Random(Config.RANDOM_SEED);

        Especie plantas = new Especie("Acacia", "planta", java.awt.Color.green);
        plantas.initialCount = Config.INITIAL_PLANTS;

        Especie herb = new Especie("Jirafa", "herbivoro", java.awt.Color.orange);
        herb.initialCount = Config.INITIAL_HERBIVORES;

        Especie carn = new Especie("Leon", "carnivoro", java.awt.Color.red);
        carn.initialCount = Config.INITIAL_CARNIVORES;

        especies.add(plantas);
        especies.add(herb);
        especies.add(carn);

        sistema.agregarParticulas(plantas, plantas.initialCount);
        sistema.agregarParticulas(herb, herb.initialCount);
        sistema.agregarParticulas(carn, carn.initialCount);

    }

    public void agregarEspecie(String nombre, java.awt.Color color, String tipo, int cantidad) {
        Especie e = new Especie(nombre, tipo, color);
        e.initialCount = Math.max(0, cantidad);
        especies.add(e);
        sistema.agregarParticulas(e, cantidad);

        historialPorEspecie.add(new ArrayList<>());
        while (historialPorEspecie.size() < especies.size()) {
            historialPorEspecie.add(new ArrayList<>());
    }
}


    public void ciclo() {
        ciclosTotales++;
        sistema.cicloEcologico();

        if (Config.EVOLUTION_ENABLED) {
            if (ciclosTotales % Config.EVOLUTION_INTERVAL_CYCLES == 0) {
                for (Especie e : especies) e.mutar(rnd);
            }
        }

        registrarHistorial();
    }

    public void simularN(int n) {
        for (int i = 0; i < n; i++) ciclo();
    }

    public Map<Especie, Integer> poblaciones() {
        return sistema.contarPorEspecie();
    }

    public void registrarHistorial() {
        Map<Especie, Integer> pobl = poblaciones();

        int plantas = 0, herb = 0, carn = 0;
        ArrayList<Integer> porEspecieActual = new ArrayList<>();

        for (Especie e : especies) {
            int cant = pobl.getOrDefault(e, 0);

            if (e.tipo.equals("planta")) plantas = cant;
            if (e.tipo.equals("herbivoro")) herb = cant;
            if (e.tipo.equals("carnivoro")) carn = cant;

            porEspecieActual.add(cant);
        }

        historialPlantas.add(plantas);
        historialHerb.add(herb);
        historialCarn.add(carn);

        if (historialPorEspecie.size() == 0) {
            for (int i = 0; i < especies.size(); i++) {
                historialPorEspecie.add(new ArrayList<>());
            }
        }

        for (int i = 0; i < porEspecieActual.size(); i++) {
            historialPorEspecie.get(i).add(porEspecieActual.get(i));
        }

        if (historialPlantas.size() > Config.MAX_HISTORY_POINTS) {
            historialPlantas.remove(0);
            historialHerb.remove(0);
            historialCarn.remove(0);
            for (var lista : historialPorEspecie) lista.remove(0);
        }
    }
    public void reiniciar() {
        ciclosTotales = 0;

        historialPlantas.clear();
        historialHerb.clear();
        historialCarn.clear();

        historialPorEspecie.clear();
        for (int i = 0; i < especies.size(); i++) {
            historialPorEspecie.add(new ArrayList<>());
        }

        sistema.particulas.clear();

        for (Especie e : especies) {
            int cantidad = e.initialCount;
            if (cantidad <= 0) {
                if (e.tipo.equals("planta")) cantidad = Math.max(20, Config.INITIAL_PLANTS);
                else if (e.tipo.equals("herbivoro")) cantidad = Math.max(5, Config.INITIAL_HERBIVORES);
                else if (e.tipo.equals("carnivoro")) cantidad = Math.max(3, Config.INITIAL_CARNIVORES);
                else cantidad = 10;
                e.initialCount = cantidad;
            }
            sistema.agregarParticulas(e, cantidad);
        }
    }
}
