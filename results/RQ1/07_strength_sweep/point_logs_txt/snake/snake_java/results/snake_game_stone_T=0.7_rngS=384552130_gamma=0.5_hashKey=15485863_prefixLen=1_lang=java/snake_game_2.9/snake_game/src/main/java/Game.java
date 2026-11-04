/**
 * Game class orchestrates the main game loop and manages game components.
 * It handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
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
        
        // Main game loop would typically go here in a real implementation
        // For now, we'll just demonstrate the basic orchestration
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
            // Handle game over - this would normally stop the game loop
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