/**
 * Game class orchestrates the main game loop and manages all game components.
 * It handles the game lifecycle including initialization, updating game state,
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
        initializeGame();
        
        // Start the game loop
        isRunning = true;
        gameLoop();
    }
    
    /**
     * Initializes the game state.
     */
    private void initializeGame() {
        // Reset snake position
        snake.reset();
        
        // Generate initial food
        food.generate(map);
        
        // Reset score
        score.reset();
    }
    
    /**
     * Main game loop that updates game state and handles user input.
     */
    private void gameLoop() {
        // In a real implementation, this would run in a separate thread
        // and handle timing, input, and rendering
        
        while (isRunning) {
            // Update game state
            update();
            
            // In a real implementation, this would handle rendering
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100); // Sleep for 100ms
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
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
    }
}