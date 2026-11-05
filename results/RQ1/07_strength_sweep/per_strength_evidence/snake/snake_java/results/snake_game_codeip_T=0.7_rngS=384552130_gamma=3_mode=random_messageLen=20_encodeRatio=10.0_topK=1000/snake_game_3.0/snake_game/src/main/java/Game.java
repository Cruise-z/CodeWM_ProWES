/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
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
     * Starts the game by initializing the food and beginning the game loop.
     */
    public void start() {
        // Initialize food at a random position
        food.generate(map);
        
        // Main game loop would typically be here
        // For this implementation, we'll simulate a single update cycle
        update();
    }

    /**
     * Updates the game state including snake movement, food consumption, and collision detection.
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
            
            // Update score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHeadPosition())) {
            // Handle game over - in a real implementation, this might reset the game or end it
            System.out.println("Game Over! Collision detected.");
        }
    }
}