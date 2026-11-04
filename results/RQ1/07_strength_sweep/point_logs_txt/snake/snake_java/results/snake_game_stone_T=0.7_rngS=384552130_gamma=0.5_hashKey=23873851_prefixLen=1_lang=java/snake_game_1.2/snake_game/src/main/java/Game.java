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
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game components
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
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
        isRunning = true;
        while (isRunning) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by processing one frame of the game.
     * This includes moving the snake, checking collisions, and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake has eaten food
        if (snake.getHeadPosition().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update the score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHeadPosition())) {
            // End the game if collision occurs
            isRunning = false;
        }
    }
    
    /**
     * Initializes the game state at the beginning of a new game session.
     */
    private void initializeGameState() {
        // Reset snake position
        snake.reset();
        
        // Generate initial food
        food.generate(map);
        
        // Reset score
        score.reset();
    }
}