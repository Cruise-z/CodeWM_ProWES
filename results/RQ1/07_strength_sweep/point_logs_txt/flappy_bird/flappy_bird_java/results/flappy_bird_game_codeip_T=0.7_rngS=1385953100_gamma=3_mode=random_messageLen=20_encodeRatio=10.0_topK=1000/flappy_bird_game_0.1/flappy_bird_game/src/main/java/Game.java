/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipes in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default pipe speed */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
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
        
        // Initialize the first pipe
        pipe = new Pipe(GAME_WIDTH);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one goes off-screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(GAME_WIDTH);
                scoreBoard.updateScore(true); // Increment score when passing a pipe
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false; // End game on collision
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= GAME_HEIGHT - Bird.DEFAULT_Y_POSITION || 
                bird.getYPosition() <= 0) {
                isRunning = false; // End game on ground/ceiling collision
            }
            
            // Simulate game tick delay (for demonstration purposes)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}