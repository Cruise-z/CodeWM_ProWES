/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 800;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** Bird instance */
    private Bird bird;
    
    /** Pipe instance */
    private Pipe pipe;
    
    /** Collision detector instance */
    private CollisionDetector collisionDetector;
    
    /** Score board instance */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(GAME_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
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
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(GAME_WIDTH);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassedBird() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                pipe.setPassedBird(true);
                scoreBoard.updateScore(true);
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}