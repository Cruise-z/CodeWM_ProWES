/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score tracking mechanism */
    private Score score;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components with default values.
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
     * Updates the game state by moving the snake, checking collisions,
     * generating new food, and updating the score.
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
     * Initializes the game components.
     * Sets up initial positions and states for all game elements.
     */
    private void initializeGame() {
        // Generate initial food position
        food.generate(map);
    }
}