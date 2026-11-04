/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird object in the game. */
    private Bird bird;
    
    /** The pipe object in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** Indicates whether the game is currently running. */
    private boolean isRunning;
    
    /** The width of the game screen. */
    private static final int SCREEN_WIDTH = 800;
    
    /** The height of the game screen. */
    private static final int SCREEN_HEIGHT = 500;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = Pipe.generate();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off-screen
            if (pipe.getXPosition() + pipe.getWidth() < 0) {
                pipe = Pipe.generate();
                scoreBoard.updateScore(); // Increase score when passing a pipe
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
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
     * Checks if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}