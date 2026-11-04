/**
 * Game class orchestrates the overall game flow.
 * It manages the snake, food, map, and score components.
 */
public class Game {
    /** The snake object in the game */
    private final Snake snake;
    
    /** The food object in the game */
    private final Food food;
    
    /** The game map */
    private final Map map;
    
    /** The score tracker */
    private final Score score;
    
    /** Flag indicating if the game is running */
    private boolean running;
    
    /** Game speed in milliseconds */
    private static final int GAME_SPEED = 150;
    
    /**
     * Constructor initializes all game components.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.running = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the update cycle.
     */
    public void start() {
        running = true;
        // Initialize food position
        food.generate(map);
        
        // Start the game loop
        while (running) {
            update();
            try {
                Thread.sleep(GAME_SPEED);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state.
     * Moves the snake, checks for collisions, and handles food consumption.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            running = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            score.update();
            food.consume();
            food.generate(map);
        }
    }
}