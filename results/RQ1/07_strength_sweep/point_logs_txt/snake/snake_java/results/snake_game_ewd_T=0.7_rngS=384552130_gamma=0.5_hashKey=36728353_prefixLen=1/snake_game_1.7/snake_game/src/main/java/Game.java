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
    
    /** Flag indicating if the game is currently running */
    private boolean isRunning;
    
    /** The delay between game updates in milliseconds */
    private static final int GAME_SPEED = 150;
    
    /**
     * Constructor initializes all game components
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.isRunning = false;
    }
    
    /**
     * Starts the game by initializing the game state and beginning the game loop
     */
    public void start() {
        // Initialize the game state
        resetGame();
        
        // Start the game loop
        isRunning = true;
        gameLoop();
    }
    
    /**
     * Resets the game to its initial state
     */
    private void resetGame() {
        snake.reset();
        food.generate(map);
        score.reset();
    }
    
    /**
     * Main game loop that updates the game state at regular intervals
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
     * Updates the game state including snake movement, food consumption, and collision detection
     */
    public void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (snake.getHead().equals(food.getPosition())) {
            snake.grow();
            food.generate(map);
            score.update();
        }
        
        // Check for collisions
        if (map.checkCollision(snake.getHead()) || snake.checkSelfCollision()) {
            isRunning = false;
            System.out.println("Game Over! Final Score: " + score.getValue());
        }
    }
}