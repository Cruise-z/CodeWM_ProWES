/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The pipe obstacle in the game. */
    private Pipe pipe;
    
    /** The collision detector for detecting collisions between game objects. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking and updating the player's score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running. */
    private boolean isRunning;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(400); // Start pipe at the right edge of the screen
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update game state
            bird.move();
            pipe.move();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            scoreBoard.updateScore(pipe);
            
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