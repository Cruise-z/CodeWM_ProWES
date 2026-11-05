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
     * Default constructor initializes all game components.
     * Sets up the snake, food, map, and score with their default configurations.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }

    /**
     * Starts the game by initializing the food and beginning the game loop.
     * This method sets up the initial game state and starts the update cycle.
     */
    public void start() {
        // Initialize food position
        food.generate(map);
        
        // Start the game loop
        // In a real implementation, this would typically involve a timer or game loop
        // For now, we'll just demonstrate the basic structure
        update();
    }

    /**
     * Updates the game state including snake movement, food consumption, collision detection,
     * and score updates. This method represents a single frame update in the game loop.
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
            // Handle game over (in a full implementation, this might reset the game)
            System.out.println("Game Over!");
        }
    }
}