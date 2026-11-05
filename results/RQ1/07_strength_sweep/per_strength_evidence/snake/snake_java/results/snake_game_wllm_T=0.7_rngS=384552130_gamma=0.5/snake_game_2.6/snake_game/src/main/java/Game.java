/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score manager for tracking player's score */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean running;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game components
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        
        // Initialize game state
        this.running = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial conditions and starts the game execution.
     */
    public void start() {
        // Set game state to running
        this.running = true;
        
        // Generate initial food position
        this.food.generate(map);
        
        // Main game loop
        while (this.running) {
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
     * Updates the game state including snake movement, collision detection, and score updates.
     * This method is called in each iteration of the game loop to advance the game.
     */
    public void update() {
        // Move the snake
        this.snake.move();
        
        // Check for collisions
        if (this.map.checkCollision(this.snake)) {
            this.running = false;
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