/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between entities.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision checks */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is currently running */
    private boolean isRunning;
    
    /** The initial x-position of the pipe */
    private static final double INITIAL_PIPE_X_POSITION = 800.0;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /**
     * Creates a new game instance with initialized game entities.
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
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off-screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            // Note: This is a simplified implementation - in a real game,
            // we would track whether the bird has passed a pipe
            // For now, we'll just check if the bird is past the pipe
            if (bird.getYPosition() > pipe.getTopPipeHeight() && 
                bird.getYPosition() < pipe.getTopPipeHeight() + pipe.getBottomPipeHeight()) {
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the current y-position of the bird.
     * 
     * @return The y-position of the bird
     */
    public double getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the x-position of the pipe.
     * 
     * @return The x-position of the pipe
     */
    public double getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return The height of the top pipe
     */
    public double getTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return The height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return pipe.getBottomPipeHeight();
    }
}