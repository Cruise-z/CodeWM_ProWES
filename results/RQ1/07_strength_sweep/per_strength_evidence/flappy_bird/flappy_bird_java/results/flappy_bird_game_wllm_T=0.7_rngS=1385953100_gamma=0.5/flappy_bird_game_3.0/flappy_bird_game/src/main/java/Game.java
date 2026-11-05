/**
 * Game class orchestrates the gameplay for the Flappy Bird game.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector to check for collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board to track the player's score */
    private ScoreBoard scoreBoard;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 500;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 400;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Start the game loop.
     * This method initializes the game state and begins the game loop.
     */
    public void startGame() {
        this.isRunning = true;
        // Initialize the first pipe
        this.pipe.generate(WINDOW_HEIGHT);
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (this.pipe.isOffScreen()) {
                this.pipe.generate(WINDOW_HEIGHT);
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe, WINDOW_HEIGHT)) {
                this.isRunning = false;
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

    /**
     * Get the current score of the player.
     *
     * @return The current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }

    /**
     * Get the bird entity.
     *
     * @return The bird object
     */
    public Bird getBird() {
        return this.bird;
    }

    /**
     * Get the pipe obstacle.
     *
     * @return The pipe object
     */
    public Pipe getPipe() {
        return this.pipe;
    }

    /**
     * Get the score board.
     *
     * @return The score board object
     */
    public ScoreBoard getScoreBoard() {
        return this.scoreBoard;
    }

    /**
     * Get the game window height.
     *
     * @return The window height
     */
    public int getWindowHeight() {
        return WINDOW_HEIGHT;
    }

    /**
     * Get the game window width.
     *
     * @return The window width
     */
    public int getWindowWidth() {
        return WINDOW_WIDTH;
    }

    /**
     * Make the bird flap upward.
     * This triggers the bird to jump when called.
     */
    public void flap() {
        this.bird.flap();
    }

    /**
     * Check if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return this.isRunning;
    }

    /**
     * Reset the game state to initial conditions.
     * This resets the bird's position, pipe position, and score.
     */
    public void resetGame() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.scoreBoard.resetScore();
        this.pipe.generate(WINDOW_HEIGHT);
        this.isRunning = false;
    }
}