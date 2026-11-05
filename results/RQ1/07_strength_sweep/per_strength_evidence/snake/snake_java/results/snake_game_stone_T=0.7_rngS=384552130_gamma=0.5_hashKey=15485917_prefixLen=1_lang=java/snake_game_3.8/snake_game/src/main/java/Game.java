/**
 * Game class orchestrates the overall game flow.
 * It manages the snake, food, map, and score components.
 */
public class Game {
    /** The snake object in the game */
    private Snake snake;
    
    /** The food object in the game */
    private Food food;
    
    /** The game map */
    private Map map;
    
    /** The score tracking object */
    private Score score;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for Game.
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
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        isRunning = true;
        
        // Initialize the game components
        snake.reset();
        food.generate(map);
        score.reset();
        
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
     * collision detection, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.generate(map);
            score.update(snake.getLength());
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead()) || snake.hasCollision()) {
            isRunning = false;
        }
    }
}