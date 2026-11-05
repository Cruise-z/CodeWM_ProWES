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
    
    /** The score manager for tracking player points */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /**
     * Default constructor initializes game components.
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
     */
    public void start() {
        isRunning = true;
        
        // Initialize the game state
        snake.reset();
        food.generate(map);
        score.reset();
        
        // Main game loop
        while (isRunning) {
            update();
            
            try {
                // Control game speed
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, food consumption,
     * collision detection, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHeadPosition().equals(food.getPosition())) {
            snake.grow();
            food.generate(map);
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHeadPosition()) || 
            snake.checkSelfCollision()) {
            isRunning = false;
        }
    }
}