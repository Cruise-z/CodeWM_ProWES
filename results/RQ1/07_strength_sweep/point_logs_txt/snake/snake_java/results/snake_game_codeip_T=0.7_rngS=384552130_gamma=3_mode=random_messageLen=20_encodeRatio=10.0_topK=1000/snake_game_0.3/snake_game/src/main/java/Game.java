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
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for Game class.
     * Initializes game components with default values.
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
        // Initialize game state
        food.generate(map);
        update();
    }
    
    /**
     * Updates the game state including snake movement, food consumption,
     * collision detection, and score updating.
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.consume();
            food.generate(map);
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
        }
    }
}