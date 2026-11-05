/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between entities.
 */
public class Game {
    
    /** The bird entity in the game */
    private final Bird bird;
    
    /** The pipe obstacle in the game */
    private final Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private final CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private final ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game window height */
    private static final int GAME_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /**
     * Constructor for Game class.
     * Initializes all game entities and sets up the game state.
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if needed
            if (pipe.getXPosition() < -pipe.getPipeWidth()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectGroundOrCeilingCollision(bird) || 
                collisionDetector.detectPipeCollision(bird, pipe)) {
                isRunning = false;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.hasPassedBird() && pipe.getXPosition() + pipe.getPipeWidth() < bird.getXPosition()) {
                pipe.setPassedBird(true);
                scoreBoard.updateScore(true);
            }
        }
    }
}