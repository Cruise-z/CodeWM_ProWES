/**
 * Game class orchestrates the main game loop and manages game components.
 * It handles the coordination between snake, food, map, and score objects.
 */
public class Game {
    // Game components
    private Snake snake;
    private Food food;
    private Map map;
    private Score score;

    /**
     * Default constructor for Game.
     * Initializes all game components with default values.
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
        // Initialize the food position
        food.generate(map);
        
        // Main game loop - this would typically be replaced with a proper game loop
        // In this simplified version, we just perform one update cycle
        update();
    }

    /**
     * Updates the state of the game including snake movement, food consumption,
     * collision detection, and score updates.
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
            
            // Update the score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Handle game over - in a real implementation this might reset or end the game
            System.out.println("Game Over! Final Score: " + score.getValue());
        }
    }
}