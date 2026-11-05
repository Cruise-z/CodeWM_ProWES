/**
 * Game class orchestrates the main game loop and manages game components.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake object representing the player's character */
    private Snake snake;
    
    /** The food object that the snake can consume */
    private Food food;
    
    /** The game map that defines boundaries and collision detection */
    private Map map;
    
    /** The score tracker for the current game session */
    private Score score;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** The delay between game updates in milliseconds */
    private static final int GAME_DELAY = 150;

    /**
     * Constructor for the Game class.
     * Initializes all game components with default values.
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
     * This method sets up the initial game conditions and starts the update loop.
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
     * Updates the game state for each frame.
     * This method handles snake movement, collision detection, food consumption, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            isRunning = false;
            return;
        }
        
        // Check if snake ate food
        if (snake.getHead().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Update score
            score.update(10);
            
            // Generate new food
            food.generate(map);
        }
    }
    
    /**
     * Resets the game to its initial state.
     * This method clears any existing game data and prepares for a new game session.
     */
    private void resetGame() {
        snake.reset();
        score.reset();
        food.generate(map);
    }
}