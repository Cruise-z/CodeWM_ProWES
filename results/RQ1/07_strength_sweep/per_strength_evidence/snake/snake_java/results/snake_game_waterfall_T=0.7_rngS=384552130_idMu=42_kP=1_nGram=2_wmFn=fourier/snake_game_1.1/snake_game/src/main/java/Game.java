/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The score tracker for the game */
    private Score score;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default constructor for Game class */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing game state and beginning the game loop.
     */
    public void start() {
        // Initialize game state
        isRunning = true;
        
        // Generate initial food
        food.generate(map);
        
        // Main game loop
        while (isRunning) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, food consumption,
     * collision detection, and score updating.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
        }
    }
}