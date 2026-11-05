/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It handles the game lifecycle including starting, updating, and managing
 * the snake, food, map, and scoring systems.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The scoring system for the game */
    private Score score;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game components with their default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
    }
    
    /**
     * Starts the game by initializing the food and beginning the game loop.
     * This method sets up the initial state of the game.
     */
    public void start() {
        // Initialize food at a random position
        food.generate(map);
        
        // Start the game loop
        update();
    }
    
    /**
     * Updates the game state by moving the snake, checking for collisions,
     * handling food consumption, and updating the score.
     * This method represents a single frame update in the game loop.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions with walls or self
        if (map.checkCollision(snake)) {
            // Handle game over scenario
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