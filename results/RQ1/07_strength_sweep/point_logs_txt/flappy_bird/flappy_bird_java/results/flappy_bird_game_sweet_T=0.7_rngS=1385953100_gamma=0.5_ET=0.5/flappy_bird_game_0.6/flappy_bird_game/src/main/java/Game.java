/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 800;
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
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
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, SCREEN_HEIGHT)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through the pipe
            // This is a simple implementation - in a real game, you'd want more precise logic
            // For now, we'll assume the bird passes the pipe once it moves past it
            // In a full implementation, this would require tracking passed pipes
            
            // Small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}