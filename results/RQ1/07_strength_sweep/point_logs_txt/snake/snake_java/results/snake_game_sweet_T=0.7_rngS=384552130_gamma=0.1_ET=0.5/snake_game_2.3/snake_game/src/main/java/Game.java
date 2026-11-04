/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and managing
 * the snake, food, map, and score components.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The score tracker for the game */
    private Score score;

    /**
     * Default constructor initializes all game components.
     * Creates a new snake, food, map, and score with default settings.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }

    /**
     * Starts the game by initializing the food and beginning the game loop.
     * This method sets up the initial state and starts the game process.
     */
    public void start() {
        // Initialize food position
        food.generate(map);
        
        // In a real implementation, this would start a game loop
        // For now, we'll just simulate a single update cycle
        update();
    }

    /**
     * Updates the game state by moving the snake, checking collisions,
     * handling food consumption, and updating the score.
     * This method represents a single frame update in the game loop.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake has eaten food
        if (map.isCollision(snake.getHead(), food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            // In a full implementation, this would trigger game over
            System.out.println("Game Over!");
        }
    }
}