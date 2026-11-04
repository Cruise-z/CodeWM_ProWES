/**
 * Game class orchestrates the main game loop and manages all game components.
 * It handles the game lifecycle including bird movement, pipe generation and movement,
 * collision detection, and score tracking.
 */
public class Game {
    
    /** The bird object representing the player-controlled entity */
    private Bird bird;
    
    /** The pipe object representing the obstacles */
    private Pipe pipe;
    
    /** Collision detector for checking collisions between game elements */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /**
     * Constructor initializes all game components
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe when current one is off-screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check if bird has passed the pipe and update score
            if (pipe.isPassed(bird.getXPosition())) {
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            Pipe[] pipes = {pipe};
            if (collisionDetector.detectCollision(bird, pipes)) {
                // Game over logic could be added here
                this.isRunning = false;
            }
            
            // In a real implementation, we would add a small delay here
            // to control the frame rate
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}