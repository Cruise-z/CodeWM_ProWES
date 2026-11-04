/**
 * Game class orchestrates the overall game lifecycle, including snake movement,
 * food generation, collision detection, and scoring.
 */
public class Game {
    /** The snake entity in the game */
    private final Snake snake;
    
    /** The food entity in the game */
    private final Food food;
    
    /** The game map that defines boundaries and collision areas */
    private final Map map;
    
    /** The scoring system for the game */
    private final Score score;
    
    /** Flag indicating if the game is currently running */
    private boolean isRunning;
    
    /**
     * Default constructor initializes all game components.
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
        // Initialize food position
        food.generate(map);
        
        // Main game loop
        while (isRunning) {
            update();
            
            try {
                // Control game speed (adjust as needed)
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, food consumption,
     * collision checking, and score updates.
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
            isRunning = false;
            System.out.println("Game Over! Final Score: " + score.getScore());
        }
    }
}