/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The scoring system for the game */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /** Delay between game updates in milliseconds */
    private static final int GAME_DELAY = 150;

    /**
     * Constructor for the Game class.
     * Initializes all game components.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        // Initialize the game state
        initializeGame();
        
        // Start the game loop
        isRunning = true;
        while (isRunning) {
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
     * Updates the game state by moving the snake, checking for collisions,
     * and handling food consumption.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead())) {
            isRunning = false;
        }
    }
    
    /**
     * Initializes the game state.
     * Sets up initial positions for snake and food.
     */
    private void initializeGame() {
        // Place snake at center of the map
        snake.setPosition(10, 10);
        
        // Generate initial food position
        food.generate(map);
    }
}