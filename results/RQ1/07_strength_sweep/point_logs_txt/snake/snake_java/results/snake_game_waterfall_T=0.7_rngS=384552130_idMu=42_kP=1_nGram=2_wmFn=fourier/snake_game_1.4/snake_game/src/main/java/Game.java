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
     * This method sets up the initial conditions and begins the continuous update cycle.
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
     * Updates the game state for each frame.
     * This method handles the core game logic including snake movement,
     * food generation, collision detection, and score updates.
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            score.update();
            food.generate(map);
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead()) || snake.hasCollidedWithSelf()) {
            isRunning = false;
        }
    }
    
    /**
     * Initializes the game state at the beginning of a new game.
     * Sets up the initial positions of the snake, food, and score.
     */
    private void initializeGame() {
        // Reset snake position
        snake.reset();
        
        // Generate initial food position
        food.generate(map);
        
        // Reset score
        score.reset();
    }
}