/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and checking for collisions and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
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
            
            // Generate a new pipe if the current one has moved off screen
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}