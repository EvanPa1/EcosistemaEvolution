public class Especie {
    public String nombre;
    public String tipo; 
    public java.awt.Color color;
    public double eficienciaEnergetica;
    public double agresividad;
    public double probReproduccion;
    public int tamaño;
    public int minViable;
    public boolean puedeComerPlantas;
    public boolean puedeComerHerbivoros;
    public int initialCount = 0;


    public Especie(String nombre, String tipo, java.awt.Color color) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.color = color;
        this.tamaño = 6;
        this.minViable = 1;

        if (tipo.equalsIgnoreCase("planta")) {
            this.eficienciaEnergetica = 0;
            this.agresividad = 0;
            this.probReproduccion = 0.40;
            this.puedeComerPlantas = false;
            this.puedeComerHerbivoros = false;
        } else if (tipo.equalsIgnoreCase("herbivoro")) {
            this.eficienciaEnergetica = 0.12;
            this.agresividad = 0.15;
            this.probReproduccion = 0.30;
            this.puedeComerPlantas = true;
            this.puedeComerHerbivoros = false;
        } else if (tipo.equalsIgnoreCase("carnivoro")) {
            this.eficienciaEnergetica = 0.10;
            this.agresividad = 0.35;
            this.probReproduccion = 0.18;
            this.puedeComerPlantas = false;
            this.puedeComerHerbivoros = true;
        } else {
            this.eficienciaEnergetica = 0.10;
            this.agresividad = 0.20;
            this.probReproduccion = 0.25;
        }
    }

    public void mutar(java.util.Random rnd) {
        if (!Config.EVOLUTION_ENABLED) return;

        this.eficienciaEnergetica *= 1 + (rnd.nextDouble() * 2 - 1) * Config.MUTATION_RATE;
        this.agresividad *= 1 + (rnd.nextDouble() * 2 - 1) * Config.MUTATION_RATE;
        this.probReproduccion *= 1 + (rnd.nextDouble() * 2 - 1) * Config.MUTATION_RATE;

        this.eficienciaEnergetica = MathUtil.clamp(this.eficienciaEnergetica, 0.01, 1.0);
        this.agresividad = MathUtil.clamp(this.agresividad, 0.0, 1.0);
        this.probReproduccion = MathUtil.clamp(this.probReproduccion, 0.01, 1.0);
    }
}
