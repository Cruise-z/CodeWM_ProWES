/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map defining boundaries and collision areas */
    private Map map;
    
    /** The score manager for tracking player points */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /** Default game width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default game height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /** Default game speed in milliseconds */
    private static final int DEFAULT_SPEED = 100;
    
    /**
     * Constructor for the Game class.
     * Initializes game entities with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
        isRunning = true;
        gameLoop();
    }
    
    /**
     * Initializes the game state including placing initial food and resetting score.
     */
    private void initializeGameState() {
        // Place initial food at a random position
        food.generate(map);
        
        // Reset the score
        score.reset();
    }
    
    /**
     * Main game loop that updates the game state continuously.
     * This method controls the timing and execution flow of the game.
     */
    private void gameLoop() {
        // Game loop continues while isRunning flag is true
        while (isRunning) {
            // Update the game state
            update();
            
            try {
                // Sleep for a short time to control game speed
                Thread.sleep(DEFAULT_SPEED);
            } catch (InterruptedException e) {
                // Restore interrupted status
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, collision detection,
     * food consumption, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Game over if collision occurs
            isRunning = false;
            return;
        }
        
        // Check if snake has eaten food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update the score
            score.update();
        }
    }
}