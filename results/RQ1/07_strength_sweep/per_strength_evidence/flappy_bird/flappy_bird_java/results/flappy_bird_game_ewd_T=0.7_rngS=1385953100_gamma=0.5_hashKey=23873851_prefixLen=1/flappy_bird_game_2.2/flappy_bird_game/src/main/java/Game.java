/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** Default screen height for the game */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    /** Default screen width for the game */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    /** Default ground height for the game */
    private static final int DEFAULT_GROUND_HEIGHT = 100;
    
    /** The bird object in the game */
    private final Bird bird;
    /** The pipe object in the game */
    private final Pipe pipe;
    /** Collision detector for checking collisions */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private final ScoreBoard scoreBoard;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    /** Flag indicating if the game is over */
    private boolean isGameOver;
    
    /**
     * Constructor for Game class.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.isGameOver = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        isGameOver = false;
        
        // Main game loop
        while (isRunning && !isGameOver) {
            update();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state for one frame.
     * This includes moving the bird and pipe, checking collisions, and updating the score.
     */
    private void update() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            isGameOver = true;
        }
        
        // Check if the bird has passed the pipe
        if (!pipe.isPassed() && bird.getX() > pipe.getX() + pipe.getPipeWidth()) {
            pipe.markAsPassed();
            scoreBoard.updateScore();
        }
        
        // Check if the bird hits the ground or ceiling
        if (bird.getY() >= DEFAULT_SCREEN_HEIGHT - DEFAULT_GROUND_HEIGHT || bird.getY() <= 0) {
            isGameOver = true;
        }
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets whether the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
    
    /**
     * Gets whether the game is over.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return isGameOver;
    }
    
    /**
     * Flaps the bird, applying an upward force.
     * This should be called when the player wants the bird to flap.
     */
    public void flap() {
        bird.flap();
    }
}