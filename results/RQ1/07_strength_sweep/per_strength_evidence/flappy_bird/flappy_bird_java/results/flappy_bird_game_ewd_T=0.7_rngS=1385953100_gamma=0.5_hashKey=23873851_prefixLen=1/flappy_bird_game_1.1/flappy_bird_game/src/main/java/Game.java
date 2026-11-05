/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 800;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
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
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate a new pipe when the current one is off screen
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check for collision
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!this.pipe.hasPassedBird() && this.pipe.getXPosition() + Pipe.PIPE_WIDTH < this.bird.getXPosition()) {
                this.pipe.setPassedBird(true);
                this.scoreBoard.updateScore(true);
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
     * Gets the current score of the game.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     * 
     * @return The bird object
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the pipe object.
     * 
     * @return The pipe object
     */
    public Pipe getPipe() {
        return this.pipe;
    }
    
    /**
     * Gets the collision detector.
     * 
     * @return The collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return this.collisionDetector;
    }
    
    /**
     * Gets the score board.
     * 
     * @return The score board
     */
    public ScoreBoard getScoreBoard() {
        return this.scoreBoard;
    }
}