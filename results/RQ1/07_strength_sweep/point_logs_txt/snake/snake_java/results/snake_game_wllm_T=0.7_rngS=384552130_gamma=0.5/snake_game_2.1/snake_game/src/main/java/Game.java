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
    
    /** Default game width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default game height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /** Default game speed in milliseconds */
    private static final int DEFAULT_SPEED = 100;
    
    /**
     * Constructor for the Game class.
     * Initializes game entities with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        isRunning = true;
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
        while (isRunning) {
            update();
            
            try {
                Thread.sleep(DEFAULT_SPEED);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, food generation,
     * collision detection, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            score.update();
            food.generate(map);
        }
    }
    
    /**
     * Initializes the game state including initial snake position and food placement.
     */
    private void initializeGameState() {
        // Place initial food
        food.generate(map);
    }
}