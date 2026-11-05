/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including starting, updating, and managing
 * the snake, food, map, and score.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The score tracking system */
    private Score score;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game entities with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }
    
    /**
     * Starts the game by initializing the food and beginning the game loop.
     * This method sets up the initial state and begins the game execution.
     */
    public void start() {
        // Initialize the food at a random position
        food.generate(map);
        
        // Main game loop would typically go here in a full implementation
        // For now, we'll just set up the initial state
    }
    
    /**
     * Updates the game state by moving the snake, checking for collisions,
     * and handling food consumption.
     * This method represents a single frame update in the game loop.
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
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            // Handle game over scenario
            // In a full implementation, this would reset the game or end it
        }
    }
}