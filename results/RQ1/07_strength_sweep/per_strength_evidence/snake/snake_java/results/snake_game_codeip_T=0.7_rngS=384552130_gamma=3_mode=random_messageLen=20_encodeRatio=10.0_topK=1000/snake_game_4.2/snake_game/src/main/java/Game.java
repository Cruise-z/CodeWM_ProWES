/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and 
 * managing interactions between the snake, food, map, and score.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are checked */
    private Map map;
    
    /** The score tracking system */
    private Score score;
    
    /** Flag to control game running state */
    private boolean isRunning;
    
    /** Game tick interval in milliseconds */
    private static final int GAME_TICK = 100;
    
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
        food.generate(map);
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            update();
            try {
                Thread.sleep(GAME_TICK);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by moving the snake, checking for collisions,
     * and handling food consumption.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake has eaten food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food position
            food.generate(map);
        }
    }
}