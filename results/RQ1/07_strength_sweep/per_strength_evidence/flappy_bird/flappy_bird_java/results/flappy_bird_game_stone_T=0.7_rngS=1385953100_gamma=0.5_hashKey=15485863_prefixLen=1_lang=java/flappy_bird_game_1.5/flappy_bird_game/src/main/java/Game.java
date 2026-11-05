/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game screen height */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Default game screen width */
    private static final int SCREEN_WIDTH = 400;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Generate initial pipe
        pipe.generate(SCREEN_HEIGHT);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off screen, generate a new one
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                pipe.generate(SCREEN_HEIGHT);
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, SCREEN_HEIGHT)) {
                isRunning = false;
            }
            
            // In a real implementation, this would include a delay or sleep
            // to control the frame rate, e.g., Thread.sleep(16); for ~60 FPS
        }
    }
    
    /**
     * Makes the bird flap.
     * Applies an upward force to the bird.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
}