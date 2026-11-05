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
     * Initializes the game with default entities.
     * Sets up the snake, food, map, and score systems.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }

    /**
     * Starts the game by initializing the food and entering the main game loop.
     * The game loop continues until the game is stopped.
     */
    public void start() {
        // Initialize food position
        food.generate(map);
        
        // Main game loop would typically run here
        // For this implementation, we'll just perform an initial update
        update();
    }

    /**
     * Updates the game state by moving the snake, checking for collisions,
     * handling food consumption, and updating the score.
     * This method represents a single frame update in the game loop.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update the score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Handle game over scenario
            System.out.println("Game Over!");
        }
    }
}