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
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /**
     * Default constructor for Game class.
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
                // Control the game speed
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by processing each game component.
     * This includes moving the snake, checking for collisions, 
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
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food at a different position
            food.generate(map.getWidth(), map.getHeight());
        }
    }
    
    /**
     * Initializes the game components with their starting states.
     */
    private void initializeGame() {
        // Reset snake to initial position
        snake.reset();
        
        // Generate initial food position
        food.generate(map.getWidth(), map.getHeight());
        
        // Reset score
        score.reset();
    }
}