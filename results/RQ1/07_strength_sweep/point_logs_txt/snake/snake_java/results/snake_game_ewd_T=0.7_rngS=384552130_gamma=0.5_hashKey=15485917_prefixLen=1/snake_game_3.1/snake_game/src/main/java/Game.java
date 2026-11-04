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
     * This method sets up the initial position of the snake and food,
     * then starts the game loop which updates the game state at regular intervals.
     */
    public void start() {
        // Initialize the game state
        resetGame();
        
        // Start the game loop
        isRunning = true;
        
        // In a real implementation, this would start a timer or thread to update the game
        // For this simplified version, we'll just call update once to demonstrate functionality
        update();
    }
    
    /**
     * Resets the game to its initial state.
     * This method repositions the snake and food, and resets the score.
     */
    private void resetGame() {
        snake.reset();
        food.generate(map);
        score.reset();
    }

    /**
     * Updates the game state.
     * This method handles the core game logic including:
     * - Moving the snake
     * - Checking for collisions
     * - Handling food consumption
     * - Updating the score
     * - Checking if the game should continue
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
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
}