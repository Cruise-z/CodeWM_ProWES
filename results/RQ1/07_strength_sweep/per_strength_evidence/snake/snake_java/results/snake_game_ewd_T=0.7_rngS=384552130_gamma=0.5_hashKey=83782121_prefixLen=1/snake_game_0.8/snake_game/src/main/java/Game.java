/**
 * Game class orchestrates the main game loop and coordinates all game components.
 * This class manages the snake, food, map, and score objects to run the game.
 */
public class Game {
    // Game components
    private final Snake snake;
    private final Food food;
    private final Map map;
    private final Score score;

    /**
     * Constructor initializes all game components.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }

    /**
     * Starts the game by initializing the food and entering the main game loop.
     */
    public void start() {
        // Initialize the game state
        food.generate(map);
        
        // Main game loop would typically be here,
        // but for this implementation we'll simulate a single update cycle
        update();
    }

    /**
     * Updates the game state including snake movement, food consumption, and collision detection.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Handle game over scenario
            System.out.println("Game Over!");
        }
    }
}