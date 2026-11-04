/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
 */
public class Game {
    
    /** The bird object in the game. */
    private Bird bird;
    
    /** The pipe object in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** Indicates whether the game is running. */
    private boolean isRunning;
    
    /**
     * Constructs a new Game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(400); // Initialize pipe at x=400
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
            // Update bird position
            bird.move();
            
            // Move pipe
            pipe.move();
            
            // Generate new pipe when current one moves off screen
            if (pipe.getXPosition() < -pipe.getWidth()) {
                pipe = new Pipe(400);
            }
            
            // Check for collision
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            scoreBoard.updateScore(pipe);
            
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