public class Config {

    public static final int WINDOW_WIDTH = 1100;
    public static final int WINDOW_HEIGHT = 700;
    public static final int FRAME_MS = 30;

    public static final int INITIAL_PLANTS = 40;
    public static final int INITIAL_HERBIVORES = 25;
    public static final int INITIAL_CARNIVORES = 12;


    public static final double TIME_STEP = 1.0;
    public static final double MAX_SPEED = 2.2;
    public static final double REPULSION_RADIUS = 18.0;
    public static final double ATTRACTION_RADIUS = 120.0;


    public static final double K_REPULSION = 0.8;
    public static final double K_ATTRACTION = 0.35;


    public static final double ENERGY_DECAY = 0.2;    
    public static final double PLANT_GROWTH = 0.6;    
    public static final int EAT_DISTANCE = 10;       
    public static final double EAT_GAIN_HERB = 36.0; 
    public static final double EAT_GAIN_CARN = 65.0;  
    public static final double EAT_LOSS_PREY = 100.0;

    public static final double REPRO_THRESHOLD = 120.0;   
    public static final double REPRO_COST_FRACTION = 0.40; 
    public static final double REPRO_BASE_PROB = 0.35;    

    public static final double MIN_ENERGY_TO_SURVIVE = 1.0; 
    public static final double BASAL_MORTALITY = 0.002; 

    public static final boolean EVOLUTION_ENABLED = true;
    public static final int EVOLUTION_INTERVAL_CYCLES = 50; 
    public static final double MUTATION_RATE = 0.06; 

    public static final int MAX_HISTORY_POINTS = 500;

    public static final long RANDOM_SEED = System.currentTimeMillis(); 
    public static final boolean DEBUG = true;

}
