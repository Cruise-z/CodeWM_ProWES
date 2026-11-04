/**
 * Game class orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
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
     * Constructor initializes all game components.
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
     */
    public void start() {
        // Initialize game components
        snake.initialize();
        food.generate(map);
        isRunning = true;
        
        // Start game loop
        while (isRunning) {
            update();
            try {
                // Control game speed (adjust as needed)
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
            food.consume();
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