/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It handles the game lifecycle including starting, updating, and rendering the game state.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food entity in the game */
    private Food food;
    
    /** The game map that defines boundaries and collision areas */
    private Map map;
    
    /** The score tracking system */
    private Score score;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Default constructor for the Game class.
     * Initializes all game entities and sets up the initial game state.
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
        initializeGameState();
        
        // Start the game loop
        isRunning = true;
        gameLoop();
    }
    
    /**
     * Initializes the game state including generating initial food position.
     */
    private void initializeGameState() {
        // Generate initial food position
        food.generate(map);
        
        // Reset score
        score.reset();
    }
    
    /**
     * Main game loop that updates the game state continuously while the game is running.
     */
    private void gameLoop() {
        while (isRunning) {
            // Update game state
            update();
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including snake movement, collision detection, and scoring.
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
            
            // Update score
            score.update();
        }
    }
}