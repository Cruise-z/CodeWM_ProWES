/**
 * Game class orchestrates the main game loop and manages all game components.
 * It handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
 */
public class Game {
    /** The snake object representing the player's character */
    private Snake snake;
    
    /** The food object that the snake can consume */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score manager for tracking and updating the player's score */
    private Score score;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** The delay between game updates in milliseconds */
    private static final int GAME_DELAY = 100;

    /**
     * Constructor for the Game class.
     * Initializes all game components and sets up the initial game state.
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
     * This method should be called once to begin gameplay.
     */
    public void start() {
        // Initialize the game state
        resetGame();
        
        // Start the game loop
        isRunning = true;
        
        // Generate initial food
        food.generate(map);
        
        // Game loop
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
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead()) || snake.hasCollidedWithSelf()) {
            // Game over
            isRunning = false;
        }
    }
    
    /**
     * Resets the game to its initial state.
     * Clears the current game data and prepares for a new game session.
     */
    private void resetGame() {
        snake.reset();
        score.reset();
        food.generate(map);
    }
}