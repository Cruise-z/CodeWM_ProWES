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
     * Initializes the snake at the center of the map, generates initial food,
     * creates a new map with default dimensions, and initializes score to zero.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        
        // Generate initial food position
        this.food.generate(map);
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial conditions and begins the main game execution.
     */
    public void start() {
        // In a real implementation, this would start a game loop
        // For now, we'll just initialize the game state
        update();
    }

    /**
     * Updates the game state by processing snake movement, checking collisions,
     * handling food consumption, and updating the score.
     * This method represents a single frame update in the game loop.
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
            // Handle game over (in a full implementation, this might reset or end the game)
            System.out.println("Game Over!");
        }
    }
}