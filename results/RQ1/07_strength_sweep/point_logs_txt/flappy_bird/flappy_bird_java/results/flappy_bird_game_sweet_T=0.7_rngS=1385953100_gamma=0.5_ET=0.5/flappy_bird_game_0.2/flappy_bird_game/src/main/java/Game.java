/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default screen height */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Default screen width */
    private static final int SCREEN_WIDTH = 800;
    
    /** Bird instance */
    private Bird bird;
    
    /** Pipe instance */
    private Pipe pipe;
    
    /** Collision detector instance */
    private CollisionDetector collisionDetector;
    
    /** Score board instance */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize game components.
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
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipe
            // This is a simplified check - in a real implementation,
            // you would need to track whether the bird has passed a pipe
            // For now, we'll just increment score every frame for demonstration
            // In a proper implementation, this would be triggered when bird crosses pipe
            
            // Small delay to control game speed (simulating game loop timing)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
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
     * Gets the bird's current y position.
     *
     * @return the bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current x position.
     *
     * @return the pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Gets the pipe's top pipe height.
     *
     * @return the pipe's top pipe height
     */
    public int getPipeTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }
}