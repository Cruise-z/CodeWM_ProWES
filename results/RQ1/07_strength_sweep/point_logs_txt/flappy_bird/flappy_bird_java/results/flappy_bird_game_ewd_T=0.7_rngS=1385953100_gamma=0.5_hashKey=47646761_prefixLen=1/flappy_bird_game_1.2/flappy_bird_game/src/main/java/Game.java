/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacles in the game */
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            this.scoreBoard.updateScore(this.pipe);
            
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
     * Triggers the bird to flap.
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     *
     * @return the bird
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the pipe object.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return this.pipe;
    }
}