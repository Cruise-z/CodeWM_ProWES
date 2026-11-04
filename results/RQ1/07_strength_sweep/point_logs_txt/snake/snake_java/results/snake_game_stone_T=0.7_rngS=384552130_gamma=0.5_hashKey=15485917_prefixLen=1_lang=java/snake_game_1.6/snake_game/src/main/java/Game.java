/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private final Snake snake;
    
    /** The food item in the game */
    private final Food food;
    
    /** The game map that defines boundaries and collision areas */
    private final Map map;
    
    /** The scoring system for the game */
    private final Score score;
    
    /** Flag indicating whether the game is currently running */
    private boolean running;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.running = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        running = true;
        // Initialize the game state
        snake.reset();
        food.generate(map);
        update();
    }
    
    /**
     * Updates the game state including snake movement, food consumption,
     * collision detection, and score updates.
     */
    public void update() {
        if (!running) {
            return;
        }
        
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.consume();
            food.generate(map);
            score.update(10);
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead()) || snake.hasCollisionWithSelf()) {
            running = false;
        }
    }
}