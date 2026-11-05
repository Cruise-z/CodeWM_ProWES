/**
 * Game class orchestrates the main game loop and manages game components.
 * It handles the initialization, updating, and rendering of the game state.
 */
public class Game {
    // Game components
    private final Snake snake;
    private final Food food;
    private final Map map;
    private final Score score;
    
    // Game state
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components with their default values.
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
        // Initialize the game components
        snake.reset();
        food.generate(map);
        // Main game loop
        while (isRunning) {
            update();
            try {
                // Small delay to control game speed
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, food consumption, 
     * collision detection, and scoring.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.consume();
            score.update();
            food.generate(map);
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
        }
    }
}