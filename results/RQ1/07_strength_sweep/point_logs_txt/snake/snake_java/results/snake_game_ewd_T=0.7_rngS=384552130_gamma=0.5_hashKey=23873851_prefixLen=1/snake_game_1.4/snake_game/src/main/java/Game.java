/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    // Game entities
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
        // Initialize food position
        food.generate(map);
        
        // Main game loop would typically run here
        // For this implementation, we'll just perform one update cycle
        update();
    }

    /**
     * Updates the game state including snake movement, food consumption,
     * collision detection, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.consume();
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