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
        // Initialize food position
        food.generate(map);
        
        // Main game loop - for demonstration purposes, we'll run just one iteration
        // In a real implementation, this would be a continuous loop with proper timing
        update();
    }

    /**
     * Updates the game state by moving the snake, checking collisions,
     * handling food consumption, and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake has eaten food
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
            // Handle game over - for now just print message
            System.out.println("Game Over!");
        }
    }
}