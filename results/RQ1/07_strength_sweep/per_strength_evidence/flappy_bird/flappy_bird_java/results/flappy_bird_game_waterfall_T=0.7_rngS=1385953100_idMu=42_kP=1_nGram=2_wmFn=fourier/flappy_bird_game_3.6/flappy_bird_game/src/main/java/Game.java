/**
 * Game class orchestrates the main game loop and manages the state of the Flappy Bird game.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default height of the screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default width of the screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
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
     * Initializes the game state and begins the main game execution.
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
            
            // Check if pipe is off screen
            if (this.pipe.isOffScreen()) {
                // Generate new pipe
                this.pipe.generate();
                
                // Update score when bird passes a pipe
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                // Game over logic can be added here
                this.isRunning = false;
            }
            
            // Check if bird hits the ground or ceiling
            if (this.bird.getYPosition() >= SCREEN_HEIGHT - 30 || 
                this.bird.getYPosition() <= 0) {
                this.isRunning = false;
            }
            
            // Simple delay to control game speed (for demonstration purposes)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * Applies an upward force to the bird to make it fly.
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the current x position of the bird.
     *
     * @return x position of the bird
     */
    public int getBirdXPosition() {
        return this.bird.getXPosition();
    }
    
    /**
     * Gets the current y position of the bird.
     *
     * @return y position of the bird
     */
    public int getBirdYPosition() {
        return this.bird.getYPosition();
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getPipeXPosition() {
        return this.pipe.getXPosition();
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.pipe.getBottomPipeHeight();
    }
}