/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe manager */
    private Pipe pipe;
    
    /** Collision detector for handling collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default width of the game window */
    private static final int WINDOW_WIDTH = 400;
    
    /** Default height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Default ground height */
    private static final int GROUND_HEIGHT = 100;
    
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
     * Starts the game loop.
     * This method initializes the game state and begins the main game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate new pipe if needed
            if (this.pipe.isOffScreen()) {
                this.pipe = new Pipe();
            }
            
            // Check if bird passed the pipe
            if (this.pipe.checkPassed(this.bird.getXPosition())) {
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
            }
            
            // Check if bird hits the ground or ceiling
            if (this.bird.getYPosition() >= WINDOW_HEIGHT - GROUND_HEIGHT || 
                this.bird.getYPosition() <= 0) {
                this.isRunning = false;
            }
            
            // Add a small delay to control game speed (simulating frame rate)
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
     * This method should be called when the user interacts with the game.
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
}