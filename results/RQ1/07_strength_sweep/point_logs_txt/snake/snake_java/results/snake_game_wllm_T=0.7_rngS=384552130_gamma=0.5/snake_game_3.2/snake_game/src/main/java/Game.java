/**
 * Game class orchestrates the main game loop and manages game entities.
 * This class handles the game lifecycle including initialization, updating game state,
 * and rendering the game.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score manager for tracking and updating player score */
    private Score score;
    
    /** Flag to control the game loop */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes game entities and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        
        // Initialize game state
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop.
     * This method sets up the initial conditions and starts the main game loop.
     */
    public void start() {
        // Initialize the game state
        initializeGame();
        
        // Start the game loop
        isRunning = true;
        while (isRunning) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state by processing all game entities.
     * This method handles snake movement, collision detection, food consumption,
     * and score updates.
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
        if (snake.getHeadPosition().equals(food.getPosition())) {
            // Grow the snake
            snake.grow();
            
            // Generate new food
            food.generate(map);
            
            // Update score
            score.update();
        }
    }
    
    /**
     * Initializes the game state including the initial position of snake and food.
     * This method sets up the starting conditions for the game.
     */
    private void initializeGame() {
        // Place snake at center of the map
        snake.setPosition(map.getCenter());
        
        // Generate initial food position
        food.generate(map);
    }
}