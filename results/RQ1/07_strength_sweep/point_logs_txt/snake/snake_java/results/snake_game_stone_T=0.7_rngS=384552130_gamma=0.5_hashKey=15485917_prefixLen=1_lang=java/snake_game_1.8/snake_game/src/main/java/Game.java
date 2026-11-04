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
    
    /** The delay between game updates in milliseconds */
    private static final int GAME_DELAY = 150;

    /**
     * Constructor initializes all game components.
     * Sets up the snake, food, map, and score systems.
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
     * This method sets up the initial position of the snake and food,
     * then starts the game loop.
     */
    public void start() {
        // Initialize the game state
        snake.reset();
        food.generate(map);
        running = true;
        
        // Start the game loop
        while (running) {
            update();
            
            try {
                Thread.sleep(GAME_DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the game state for each frame.
     * This method handles snake movement, food consumption, collision detection,
     * and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.generate(map);
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead()) || snake.checkSelfCollision()) {
            running = false;
        }
    }
}