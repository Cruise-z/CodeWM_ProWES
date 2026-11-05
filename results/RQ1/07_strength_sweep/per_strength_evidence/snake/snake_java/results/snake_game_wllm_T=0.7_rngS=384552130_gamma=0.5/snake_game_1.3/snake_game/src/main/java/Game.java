/**
 * Game class orchestrates the main game loop and manages game entities.
 * It handles the game lifecycle including initialization, updates, and rendering.
 */
public class Game {
    /** The snake entity in the game */
    private Snake snake;
    
    /** The food item in the game */
    private Food food;
    
    /** The game map where snake moves and collisions are detected */
    private Map map;
    
    /** The score tracker for the game */
    private Score score;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Game speed in milliseconds between updates */
    private static final int GAME_SPEED = 150;
    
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
        isRunning = true;
        
        // Initialize the game state
        initializeGameState();
        
        // Start the game loop
        gameLoop();
    }
    
    /**
     * Initializes the game state including food placement and initial snake position.
     */
    private void initializeGameState() {
        // Generate initial food position
        food.generate(map);
        
        // Initialize snake at center of map
        snake.reset(map);
    }
    
    /**
     * Main game loop that updates the game state and renders the game.
     */
    private void gameLoop() {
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
            
            // Update score
            score.update();
            
            // Generate new food
            food.generate(map);
        }
    }
}