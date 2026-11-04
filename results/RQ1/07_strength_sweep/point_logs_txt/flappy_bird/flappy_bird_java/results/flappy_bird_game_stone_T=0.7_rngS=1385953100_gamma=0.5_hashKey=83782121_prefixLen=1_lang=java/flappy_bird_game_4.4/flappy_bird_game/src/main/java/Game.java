/**
 * Game orchestrates the main game loop and manages the state of all game components.
 * This class handles the coordination between the bird, pipes, collision detection,
 * and score tracking.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The pipe object representing obstacles */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** The default width of the game window */
    private static final int WINDOW_WIDTH = 400;
    
    /** The default height of the game window */
    private static final int WINDOW_HEIGHT = 500;

    /**
     * Creates a new Game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(WINDOW_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game processing.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Move pipe
            pipe.move();
            
            // Generate new pipe if needed
            if (pipe.isOffScreen()) {
                pipe = new Pipe(WINDOW_WIDTH);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            // For simplicity, we'll assume the bird passes the pipe once
            // In a full implementation, this would need to track pipe passage properly
            // Here we just update score every frame for demonstration purposes
            scoreBoard.updateScore();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20); // ~50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}