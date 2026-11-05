/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision logic */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default time interval between game updates (milliseconds) */
    private static final int GAME_UPDATE_INTERVAL = 100;
    
    /**
     * Constructor initializes all game components
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop
     */
    public void startGame() {
        this.isRunning = true;
        
        // Initial pipe generation
        this.pipe.generate();
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe needs to be regenerated
            if (this.pipe.getXPosition() < -this.pipe.getWidth()) {
                this.pipe.generate();
            }
            
            // Check if bird has passed the pipe
            if (this.pipe.isPassed(this.bird.getXPosition())) {
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
            }
            
            // Simple delay to control game speed
            try {
                Thread.sleep(GAME_UPDATE_INTERVAL);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Triggers the bird to flap upward
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score
     *
     * @return current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current Y position
     *
     * @return bird's Y position
     */
    public int getBirdYPosition() {
        return this.bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current X position
     *
     * @return pipe's X position
     */
    public int getPipeXPosition() {
        return this.pipe.getXPosition();
    }
}