/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 500;
    
    /** Default game screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Bird instance for game play */
    private Bird bird;
    
    /** Pipe instance for game play */
    private Pipe pipe;
    
    /** Collision detector for game play */
    private CollisionDetector collisionDetector;
    
    /** Score board for game play */
    private ScoreBoard scoreBoard;
    
    /** Current screen height */
    private int screenHeight;
    
    /** Current screen width */
    private int screenWidth;
    
    /** Flag to indicate if game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes game components with default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game loop.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Initialize the first pipe
        this.pipe.generate(this.screenHeight);
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen, generate new one
            if (this.pipe.isOffScreen()) {
                this.pipe.generate(this.screenHeight);
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe, this.screenHeight)) {
                this.isRunning = false;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method triggers the bird's flapping action.
     */
    public void flap() {
        this.bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current position.
     *
     * @return The bird's y-coordinate position
     */
    public int getBirdYPosition() {
        return this.bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current position.
     *
     * @return The pipe's x-coordinate position
     */
    public int getPipeXPosition() {
        return this.pipe.getXPosition();
    }
    
    /**
     * Gets the pipe's top pipe height.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return this.pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the pipe's bottom pipe height.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return this.pipe.getBottomPipeHeight();
    }
}