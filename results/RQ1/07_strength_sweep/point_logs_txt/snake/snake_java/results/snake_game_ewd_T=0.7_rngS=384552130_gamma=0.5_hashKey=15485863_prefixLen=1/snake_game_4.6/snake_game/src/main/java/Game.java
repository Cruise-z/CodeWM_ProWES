/**
 * Game class orchestrates the main game loop and manages game components.
 * It handles the initialization, updating, and rendering of the game state.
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
        // Initialize the food position
        food.generate(map);
        
        // Main game loop would go here in a real implementation
        // For now, we just demonstrate the orchestration
        update();
    }

    /**
     * Updates the game state including snake movement, food consumption, and scoring.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.consume();
            score.update();
            food.generate(map);
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            // Handle game over - in a real implementation this would reset or end the game
            System.out.println("Game Over!");
        }
    }
}