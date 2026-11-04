/**
 * Game class orchestrates the main game loop and manages game components.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    // Game components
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
        
        // Main game loop would typically be here in a real implementation
        // For this exercise, we'll simulate a single update cycle
        update();
    }

    /**
     * Updates the game state by moving the snake, checking for collisions,
     * handling food consumption, and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            // Handle game over condition
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update the score
            score.update(10); // Add 10 points for eating food
        }
    }
}