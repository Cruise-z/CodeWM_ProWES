/**
 * Game class orchestrates the gameplay for the Flappy Bird game.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board to track the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 500;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 400;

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
     * This method initializes the game state and begins the gameplay.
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
            
            // Check if pipe is off screen and generate a new one
            if (this.pipe.isOffScreen()) {
                this.pipe.generate(WINDOW_HEIGHT);
                // Update score when bird passes the pipe
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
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
     * Get the current score.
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
     * Get the collision detector.
     *
     * @return The collision detector object
     */
    public CollisionDetector getCollisionDetector() {
        return this.collisionDetector;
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
}