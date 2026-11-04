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
        // Mark the game as running
        this.isRunning = true;
        
        // Generate initial food position
        this.food.generate(map);
        
        // Main game loop
        while (this.isRunning) {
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
     * Updates the game state including snake movement, collision detection,
     * food consumption, and score updates.
     * This method represents a single frame update in the game loop.
     */
    public void update() {
        // Move the snake
        this.snake.move();
        
        // Check for collisions
        if (this.map.checkCollision(this.snake)) {
            // Game over logic would go here
            this.isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (this.snake.getHead().equals(this.food.getPosition())) {
            // Grow the snake
            this.snake.grow();
            
            // Update score
            this.score.update();
            
            // Generate new food
            this.food.generate(this.map);
        }
    }
}