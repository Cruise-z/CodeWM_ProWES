/**
 * Game class orchestrates the main game loop and manages game components.
 * It handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    // Game components
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;

    /**
     * Default constructor for the Game class.
     * Initializes all game components with their default settings.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }

    /**
     * Starts the game by initializing the food position and entering the main game loop.
     * This method sets up the initial game state and begins the update cycle.
     */
    public void start() {
        // Initialize the food at a random position
        food.generate(map);
        
        // Main game loop would typically run here
        // For simplicity in this implementation, we'll just perform one update cycle
        update();
    }

    /**
     * Updates the game state by moving the snake, checking for collisions,
     * handling food consumption, and updating the score.
     * This method represents a single frame of the game loop.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            // Handle game over condition
            return;
        }
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update the score
            score.update();
        }
    }
}