/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class handles the coordination between the bird, pipes, collision detection,
 * and score management.
 */
public class Game {
    
    /** The bird object in the game. */
    private Bird bird;
    
    /** The pipe object in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running. */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(400); // Start pipe at x=400
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one goes off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(400);
            }
            
            // Check for collision
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipe
            if (!pipe.isScored() && pipe.getXPosition() < 50) {
                pipe.setScored();
                scoreBoard.updateScore();
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}