/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
 */
public class Game {
    // Game entities
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;
    
    // Game state
    private boolean isRunning;
    
    /**
     * Constructor initializes game entities and sets initial game state.
     */
    public Game() {
        // Initialize game entities
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        
        // Set initial game state
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // Initialize game state
        isRunning = true;
        
        // Generate initial food position
        food.generate(map);
        
        // Main game loop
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
     * Updates the game state including snake movement, food consumption,
     * collision detection, and scoring.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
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
            // End the game if collision occurs
            isRunning = false;
        }
    }
}