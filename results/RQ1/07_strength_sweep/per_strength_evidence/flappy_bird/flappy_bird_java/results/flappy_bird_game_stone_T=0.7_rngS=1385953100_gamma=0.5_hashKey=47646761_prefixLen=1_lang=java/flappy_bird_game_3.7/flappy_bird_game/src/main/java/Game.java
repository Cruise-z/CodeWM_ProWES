/**
 * Game orchestrates the main game loop and manages all game components.
 * It handles the coordination between the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;
    
    /** The threshold for generating a new pipe */
    private static final int PIPE_GENERATION_THRESHOLD = 300;
    
    /** The current distance traveled by the pipe */
    private int pipeDistanceTraveled;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.pipeDistanceTraveled = 0;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when needed
            pipeDistanceTraveled += 3; // Assuming SPEED is 3
            if (pipeDistanceTraveled >= PIPE_GENERATION_THRESHOLD) {
                pipe.generate();
                pipeDistanceTraveled = 0;
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when passing a pipe
            // Note: In a real implementation, this would need more sophisticated logic
            // to track when the bird actually passes through the pipe
            // For simplicity, we'll assume a fixed condition here
            if (pipe.getX() + pipe.getWidth() < 100) { // Bird's x position is fixed at 100
                scoreBoard.updateScore();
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