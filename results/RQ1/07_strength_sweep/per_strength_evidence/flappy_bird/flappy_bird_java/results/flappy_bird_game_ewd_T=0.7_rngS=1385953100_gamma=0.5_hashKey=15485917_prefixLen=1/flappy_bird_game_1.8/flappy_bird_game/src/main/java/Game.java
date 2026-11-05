/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class handles the coordination between the bird, pipes, collision detection,
 * and score management.
 */
public class Game {
    
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The pipe entity in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running. */
    private boolean isRunning;
    
    /** The initial x-position for the pipe. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for tracking pipe generation. */
    private int pipeGenerationCounter;
    
    /**
     * Creates a new Game instance and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update pipe position
            pipe.move();
            
            // Generate new pipe periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipe = new Pipe(INITIAL_PIPE_X);
                pipeGenerationCounter = 0;
            }
            
            // Check for collision
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Check if bird passed the pipe
            if (!pipe.isPassedBird() && pipe.getXPosition() + pipe.getWidth() < 50) {
                pipe.markAsPassed();
                scoreBoard.updateScore();
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= 400 - bird.getHeight() || bird.getYPosition() <= 0) {
                isRunning = false;
                break;
            }
            
            // Simulate game tick delay (for demonstration purposes)
            try {
                Thread.sleep(20); // Sleep for 20 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}