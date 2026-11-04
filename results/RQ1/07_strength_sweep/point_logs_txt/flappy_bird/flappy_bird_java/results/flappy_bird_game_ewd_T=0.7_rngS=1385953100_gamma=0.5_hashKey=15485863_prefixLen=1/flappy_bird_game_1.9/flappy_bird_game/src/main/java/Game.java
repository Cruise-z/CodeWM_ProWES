/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default screen height for the game */
    private static final int DEFAULT_SCREEN_HEIGHT = 500;
    
    /** Default screen width for the game */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default minimum height for pipes */
    private static final int DEFAULT_MIN_PIPE_HEIGHT = 50;
    
    /** Default maximum height for pipes */
    private static final int DEFAULT_MAX_PIPE_HEIGHT = 350;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Current game state */
    private boolean isRunning;
    
    /** Screen height */
    private int screenHeight;
    
    /** Screen width */
    private int screenWidth;
    
    /** Minimum pipe height */
    private int minPipeHeight;
    
    /** Maximum pipe height */
    private int maxPipeHeight;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.minPipeHeight = DEFAULT_MIN_PIPE_HEIGHT;
        this.maxPipeHeight = DEFAULT_MAX_PIPE_HEIGHT;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen and generate a new one
            if (pipe.isOffScreen(screenWidth)) {
                pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, screenHeight)) {
                isRunning = false;
            }
            
            // Small delay to control game speed (simulated)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Resets the game to its initial state.
     */
    public void resetGame() {
        bird = new Bird();
        pipe = new Pipe();
        scoreBoard.resetScore();
        isRunning = false;
    }
}