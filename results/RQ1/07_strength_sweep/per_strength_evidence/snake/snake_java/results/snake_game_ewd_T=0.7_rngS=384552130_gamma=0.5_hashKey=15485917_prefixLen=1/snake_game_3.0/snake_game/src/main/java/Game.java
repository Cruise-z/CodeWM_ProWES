/**
 * Game class orchestrates the main game loop and manages game components.
 * This class handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score tracking system */
    private Score score;
    
    /** Flag indicating if the game is currently running */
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
     * Starts the game by initializing components and beginning the game loop.
     * This method sets up the initial game state and starts the update loop.
     */
    public void start() {
        // Initialize the game components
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
     * Updates the game state.
     * This method handles the core game logic including snake movement,
     * food consumption, collision detection, and score updates.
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
            
            // Generate new food
            food.generate(map);
            
            // Update the score
            score.update();
        }
    }
    
    /**
     * Initializes the game components.
     * Sets up the initial position of the snake and food.
     */
    private void initializeGame() {
        // Initialize snake at center of map
        snake.setInitialPosition(map);
        
        // Generate initial food
        food.generate(map);
    }
}