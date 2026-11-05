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
     * Initializes the game state including food placement and initial snake position.
     */
    private void initializeGameState() {
        // Generate initial food position
        food.generate(map);
        
        // Reset snake position and direction
        snake.reset();
    }
    
    /**
     * Main game loop that updates the game state and checks for collisions.
     */
    private void gameLoop() {
        while (isRunning) {
            // Update game state
            update();
            
            try {
                // Add a small delay to control game speed
                Thread.sleep(DEFAULT_SPEED);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, food consumption, and collision detection.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHeadPosition().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHeadPosition()) || 
            snake.checkSelfCollision()) {
            // Game over logic can be added here
            isRunning = false;
        }
    }
}