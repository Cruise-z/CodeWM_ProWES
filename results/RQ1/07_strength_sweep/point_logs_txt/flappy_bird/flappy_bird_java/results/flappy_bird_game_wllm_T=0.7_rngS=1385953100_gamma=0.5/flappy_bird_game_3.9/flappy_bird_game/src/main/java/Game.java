/**
 * Game class orchestrates the game flow by managing the bird, pipes,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Handles collision detection between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** Flag indicating if the game is over */
    private boolean isGameOver;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameOver = false;
    }

    /**
     * Starts the game loop by initializing the first pipe and handling
     * the game logic in each iteration.
     */
    public void startGame() {
        // Initialize the first pipe
        pipe.generate(SCREEN_HEIGHT);
        
        // Game loop
        while (!isGameOver) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off-screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(); // Create a new pipe
                pipe.generate(SCREEN_HEIGHT);
                scoreBoard.updateScore(); // Increment score when passing a pipe
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isGameOver = true;
            }
            
            // Add a small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is typically called when the player interacts with the game.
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
     * Checks if the game is over.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return isGameOver;
    }
}