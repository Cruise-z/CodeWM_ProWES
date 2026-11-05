/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and managing
 * the snake, food, map, and score.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The score manager for tracking player's score */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean running;
    
    /**
     * Default constructor for Game class.
     * Initializes all game entities and sets up the initial game state.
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
     * This method sets up the initial conditions and begins the game execution.
     */
    public void start() {
        // Initialize game state
        running = true;
        
        // Generate initial food position
        food.generate(map);
        
        // Main game loop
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
     * Updates the game state for each frame.
     * This method handles snake movement, collision detection, food consumption,
     * and score updates.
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
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
    }
}