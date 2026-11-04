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
     * Initializes all game entities with their default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing game state and beginning the game loop.
     * This method sets up the initial conditions and starts the game execution.
     */
    public void start() {
        // Initialize the game state
        isRunning = true;
        
        // Generate initial food position
        food.generate(map);
        
        // Main game loop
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
     * This includes moving the snake, checking collisions, and handling food consumption.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake has eaten food
        if (snake.getHeadX() == food.getX() && snake.getHeadY() == food.getY()) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food at a different location
            food.generate(map);
        }
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake) || snake.checkSelfCollision()) {
            // End the game if collision occurs
            isRunning = false;
        }
    }
}