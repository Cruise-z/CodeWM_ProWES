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
     * Constructs a new Game instance with default entities.
     * Initializes the snake, food, map, and score.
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
        
        // Start the game loop (in a real implementation, this would be a timer or thread)
        // For now, we'll simulate a simple update cycle
        update();
    }

    /**
     * Updates the game state by moving the snake, checking collisions,
     * handling food consumption, and updating the score.
     * This method represents a single frame/update in the game loop.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            // Handle game over (in a real implementation, this would end the game)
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