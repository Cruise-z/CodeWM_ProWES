/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score tracking system */
    private Score score;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game entities and sets up the initial game state.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method prepares the game entities and begins the update cycle.
     */
    public void start() {
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
        isRunning = true;
        
        // Generate initial food
        food.generate(map);
        
        // Main game loop
        while (isRunning) {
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
     * Updates the game state by moving the snake, checking for collisions,
     * and handling food consumption.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update the score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
    }
    
    /**
     * Initializes the game state before starting the main loop.
     * Sets up initial positions and states for all game entities.
     */
    private void initializeGameState() {
        // Reset snake position and length
        snake.reset();
        
        // Reset score
        score.reset();
    }
}