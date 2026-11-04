/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    // Game entities
    private final Snake snake;
    private final Food food;
    private final Map map;
    private final Score score;

    /**
     * Default constructor initializes all game components.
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
        // Initialize the food at a random position
        food.generate(map);
        
        // Main game loop would typically run here in a real implementation
        // For this exercise, we'll just demonstrate the basic structure
        update();
    }

    /**
     * Updates the game state including snake movement, food consumption, and collision detection.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.consume();
            food.generate(map);
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Handle game over scenario
            System.out.println("Game Over!");
        }
    }
}