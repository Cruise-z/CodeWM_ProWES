/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The score tracker for the game */
    private Score score;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for Game class.
     * Initializes game components with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing and beginning the game loop.
     * This method sets up the initial state and starts the game process.
     */
    public void start() {
        // Initialize the game state
        initializeGame();
        
        // Start the game loop
        isRunning = true;
        while (isRunning) {
            update();
            try {
                // Add a small delay to control game speed
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state for each frame.
     * This method handles snake movement, collision detection, and scoring.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            score.update();
            food.generate();
        }
    }
    
    /**
     * Initializes the game state before starting the game loop.
     * Sets up initial positions for snake and food.
     */
    private void initializeGame() {
        // Place snake at center of map
        snake.setPosition(10, 10);
        
        // Generate initial food position
        food.generate();
    }
}