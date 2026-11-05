/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score manager for tracking and updating the player's score */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game entities and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial conditions and starts the game execution.
     */
    public void start() {
        // Set game state to running
        this.isRunning = true;
        
        // Generate initial food position
        this.food.generate(map);
        
        // Main game loop
        while (isRunning) {
            // Update game state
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
     * Updates the game state for each frame.
     * This method handles snake movement, collision detection, food consumption,
     * and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Game over condition
            isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHeadPosition().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
    }
}