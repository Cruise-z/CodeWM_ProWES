/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        // Initialize the game state
        isRunning = true;
        
        // Generate the first pipe
        pipe.generate(SCREEN_HEIGHT);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe, SCREEN_HEIGHT)) {
                isRunning = false;
                break;
            }
            
            // Check if bird passed the pipe
            if (pipe.getXPosition() + pipe.getPipeSpeed() < bird.getXPosition()) {
                scoreBoard.updateScore();
                pipe.generate(SCREEN_HEIGHT);
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}