/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    /** Default height of the game screen */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** Default width of the game screen */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default minimum pipe height */
    private static final int DEFAULT_MIN_PIPE_HEIGHT = 50;
    
    /** Default maximum pipe height */
    private static final int DEFAULT_MAX_PIPE_HEIGHT = 300;
    
    /** Default ground level */
    private static final int DEFAULT_GROUND_LEVEL = 550;
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe in the game */
    private Pipe pipe;
    
    /** Collision detector for game objects */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if game is running */
    private boolean isRunning;
    
    /** Height of the game screen */
    private int screenHeight;
    
    /** Width of the game screen */
    private int screenWidth;
    
    /** Minimum allowed pipe height */
    private int minPipeHeight;
    
    /** Maximum allowed pipe height */
    private int maxPipeHeight;
    
    /** Ground level position */
    private int groundLevel;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.minPipeHeight = DEFAULT_MIN_PIPE_HEIGHT;
        this.maxPipeHeight = DEFAULT_MAX_PIPE_HEIGHT;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe when current pipe moves off screen
            if (pipe.getXPosition() + 52 < 0) {
                pipe.generate(screenHeight, minPipeHeight, maxPipeHeight);
            }
            
            // Check for collisions
            boolean groundCollision = collisionDetector.checkGroundCollision(
                bird.getYPosition(), 
                groundLevel
            );
            
            boolean ceilingCollision = collisionDetector.checkCeilingCollision(
                bird.getYPosition()
            );
            
            boolean pipeCollision = collisionDetector.checkPipeCollision(
                bird.getXPosition(),
                bird.getYPosition(),
                pipe.getXPosition(),
                52,  // pipe width
                pipe.getTopPipeHeight(),
                pipe.getBottomPipeHeight(),
                pipe.getGapSize(),
                screenHeight
            );
            
            // Handle collisions
            if (groundCollision || ceilingCollision || pipeCollision) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            if (!pipe.hasPassedBird() && bird.getXPosition() > pipe.getXPosition() + 52) {
                pipe.setPassedBird(true);
                scoreBoard.updateScore(true);
            }
            
            // Small delay to control game speed (simulated)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current Y position.
     * 
     * @return bird's Y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current X position.
     * 
     * @return pipe's X position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
}