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
     * This method sets up the initial state and starts the game process.
     */
    public void start() {
        // Initialize the game state
        initializeGame();
        
        // Start the game loop
        isRunning = true;
        while (isRunning) {
            update();
            
            try {
                // Add a small delay to control game speed
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by processing all game entities.
     * This includes moving the snake, checking for collisions,
     * generating new food when needed, and updating the score.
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
     * Initializes the game state at the beginning of a new game.
     * Sets up initial positions for snake and food.
     */
    private void initializeGame() {
        // Reset snake position
        snake.reset();
        
        // Generate initial food
        food.generate(map);
    }
}