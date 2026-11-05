/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score tracking mechanism */
    private Score score;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing components and beginning the game loop.
     * This method sets up the initial state and begins the main game cycle.
     */
    public void start() {
        // Initialize the game state
        isRunning = true;
        
        // Generate initial food position
        food.generate(map);
        
        // Start the game loop
        while (isRunning) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state for each frame.
     * This includes moving the snake, checking collisions, and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake has eaten food
        if (snake.getHeadPosition().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHeadPosition())) {
            isRunning = false;
        }
    }
}