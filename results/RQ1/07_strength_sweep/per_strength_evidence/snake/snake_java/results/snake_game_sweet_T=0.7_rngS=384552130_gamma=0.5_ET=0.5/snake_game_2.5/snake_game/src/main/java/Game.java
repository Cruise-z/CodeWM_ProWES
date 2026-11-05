/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private final Snake snake;
    
    /** The food entity in the game */
    private final Food food;
    
    /** The game map that defines boundaries and collision areas */
    private final Map map;
    
    /** The scoring system for the game */
    private final Score score;
    
    /** Flag to control the game loop */
    private boolean running;
    
    /**
     * Constructs a new Game instance with default game entities.
     * Initializes all game components with their default settings.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.running = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial conditions and starts the game execution.
     */
    public void start() {
        // Initialize the game state
        running = true;
        
        // Generate initial food position
        food.generate(map);
        
        // Main game loop
        while (running) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by processing snake movement,
     * checking for collisions, and handling food consumption.
     * This method represents a single frame update in the game loop.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            running = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
    }
}