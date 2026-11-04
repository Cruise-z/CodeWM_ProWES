/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private final Snake snake;
    
    /** The food item in the game */
    private final Food food;
    
    /** The game map that defines boundaries and collision areas */
    private final Map map;
    
    /** The scoring system for the game */
    private final Score score;
    
    /** Flag indicating whether the game is currently running */
    private boolean running;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components with default values.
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
     */
    public void start() {
        running = true;
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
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
     * Updates the game state including snake movement, food generation,
     * collision detection, and score updates.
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
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
    }
    
    /**
     * Initializes the initial game state including food placement.
     */
    private void initializeGameState() {
        // Generate initial food position
        food.generate(map);
    }
}