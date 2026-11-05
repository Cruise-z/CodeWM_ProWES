/**
 * Game class orchestrates the overall game lifecycle.
 * It manages the snake, food, map, and score components.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map where all elements exist */
    private Map map;
    
    /** The score tracking component */
    private Score score;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components.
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
     */
    public void start() {
        isRunning = true;
        // Initialize food position
        food.generate(map);
        
        // Main game loop
        while (isRunning) {
            update();
            
            try {
                // Control game speed
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state.
     * This includes moving the snake, checking for collisions,
     * handling food consumption, and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            isRunning = false;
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