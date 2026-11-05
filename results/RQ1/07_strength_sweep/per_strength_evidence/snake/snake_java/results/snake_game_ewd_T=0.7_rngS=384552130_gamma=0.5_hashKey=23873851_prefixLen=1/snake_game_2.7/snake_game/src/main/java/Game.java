/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle, updates game state, and coordinates
 * between different game components like Snake, Food, Map, and Score.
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
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Delay between game updates in milliseconds */
    private static final int GAME_SPEED = 100;
    
    /**
     * Constructor initializes all game components.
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
        while (isRunning) {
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
     * Updates the game state including snake movement, food handling,
     * collision detection, and score updates.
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
            snake.grow();
            food.generate(map);
            score.update();
        }
    }
    
    /**
     * Initializes the game state at the beginning of a new game.
     */
    private void initializeGameState() {
        // Reset snake position and size
        snake.reset();
        
        // Generate initial food position
        food.generate(map);
        
        // Reset score
        score.reset();
    }
}