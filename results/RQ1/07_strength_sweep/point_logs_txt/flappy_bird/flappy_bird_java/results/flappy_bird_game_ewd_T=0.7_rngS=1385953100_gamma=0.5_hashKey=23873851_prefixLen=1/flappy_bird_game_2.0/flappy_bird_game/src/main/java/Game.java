/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game speed */
    private static final int DEFAULT_GAME_SPEED = 100;
    
    /** Game speed in milliseconds */
    private final int gameSpeed;

    /**
     * Constructor for Game class.
     * Initializes all game components and sets up the game state.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.gameSpeed = DEFAULT_GAME_SPEED;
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
            
            // Generate a new pipe if the current one is off-screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectPipeCollision(bird, pipe) ||
                collisionDetector.detectGroundCollision(bird) ||
                collisionDetector.detectCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Check if bird passed the pipe
            if (!pipe.isPassedBird() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.setPassedBird(true);
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(gameSpeed);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}