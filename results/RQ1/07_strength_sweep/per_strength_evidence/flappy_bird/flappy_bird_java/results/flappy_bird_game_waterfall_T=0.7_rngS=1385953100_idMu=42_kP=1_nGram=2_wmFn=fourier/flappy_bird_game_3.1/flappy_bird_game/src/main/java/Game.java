/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player-controlled character */
    private Bird bird;
    
    /** The pipe object representing the obstacles in the game */
    private Pipe pipe;
    
    /** Collision detector responsible for detecting collisions between game elements */
    private CollisionDetector collisionDetector;
    
    /** Score board managing the current game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 400;
    
    /**
     * Constructor initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop and initializes the game state.
     * This method sets up the game and begins the main game execution cycle.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Initialize the first pipe
        this.pipe.generate();
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen, if so generate a new one
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe) ||
                this.collisionDetector.detectGroundCeilingCollision(this.bird)) {
                // Game over logic would go here
                this.isRunning = false;
                break;
            }
            
            // Check if bird has passed the pipe
            if (!this.pipe.isPassed() && this.bird.getXPosition() > this.pipe.getXPosition() + this.pipe.getWidth()) {
                this.pipe.markAsPassed();
                this.scoreBoard.updateScore();
            }
        }
    }
}