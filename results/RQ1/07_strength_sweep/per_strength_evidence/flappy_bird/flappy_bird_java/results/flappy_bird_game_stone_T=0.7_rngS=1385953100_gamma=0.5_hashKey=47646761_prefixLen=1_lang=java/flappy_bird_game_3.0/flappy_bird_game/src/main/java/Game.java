/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    
    /** Default ground level for the bird */
    private static final int DEFAULT_GROUND_LEVEL = 500;
    
    /** Default ceiling level for the bird */
    private static final int DEFAULT_CEILING_LEVEL = 0;
    
    /** Default screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** The bird entity in the game */
    private final Bird bird;
    
    /** The pipe obstacles in the game */
    private final Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private final CollisionDetector collisionDetector;
    
    /** Score board for managing game score */
    private final ScoreBoard scoreBoard;
    
    /** Ground level for boundary checking */
    private final int groundLevel;
    
    /** Ceiling level for boundary checking */
    private final int ceilingLevel;
    
    /** Screen width for boundary checking */
    private final int screenWidth;
    
    /** Screen height for boundary checking */
    private final int screenHeight;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(
            new Bird(),
            new Pipe(),
            new CollisionDetector(),
            new ScoreBoard(),
            DEFAULT_GROUND_LEVEL,
            DEFAULT_CEILING_LEVEL,
            DEFAULT_SCREEN_WIDTH,
            DEFAULT_SCREEN_HEIGHT
        );
    }
    
    /**
     * Constructs a new Game with specified parameters.
     *
     * @param bird The bird entity
     * @param pipe The pipe obstacle
     * @param collisionDetector The collision detector
     * @param scoreBoard The score board
     * @param groundLevel The ground level for boundary checking
     * @param ceilingLevel The ceiling level for boundary checking
     * @param screenWidth The screen width for boundary checking
     * @param screenHeight The screen height for boundary checking
     */
    public Game(
        Bird bird,
        Pipe pipe,
        CollisionDetector collisionDetector,
        ScoreBoard scoreBoard,
        int groundLevel,
        int ceilingLevel,
        int screenWidth,
        int screenHeight
    ) {
        this.bird = bird;
        this.pipe = pipe;
        this.collisionDetector = collisionDetector;
        this.scoreBoard = scoreBoard;
        this.groundLevel = groundLevel;
        this.ceilingLevel = ceilingLevel;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if needed
            if (pipe.isOffScreen()) {
                pipe.generate(screenHeight);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird, groundLevel, ceilingLevel)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                pipe.markAsPassed();
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap (jump).
     * This method is called when the player interacts with the game.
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
     * Resets the game to its initial state.
     */
    public void resetGame() {
        bird.flap(); // Reset bird position
        pipe.generate(screenHeight); // Reset pipe position
        scoreBoard.resetScore(); // Reset score
        isRunning = false; // Ensure game isn't running
    }
}