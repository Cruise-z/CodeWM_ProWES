/**
 * Game orchestrates the main game loop and manages all game components.
 * It handles the game lifecycle, updates game state, and coordinates between
 * the snake, food, map, and score components.
 */
public class Game {
    // Game components
    private final Snake snake;
    private final Food food;
    private final Map map;
    private final Score score;

    /**
     * Default constructor initializes all game components with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }

    /**
     * Starts the game by initializing the food and entering the main game loop.
     * The game loop continues until the snake collides with itself or the walls.
     */
    public void start() {
        // Initialize food position
        food.generate(map);
        
        // Main game loop
        while (!map.checkCollision(snake)) {
            // Update game state
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic can be added here if needed
        System.out.println("Game Over! Final Score: " + score.getScore());
    }

    /**
     * Updates the game state by moving the snake, checking for food consumption,
     * and updating the score.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHeadPosition().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
    }
}