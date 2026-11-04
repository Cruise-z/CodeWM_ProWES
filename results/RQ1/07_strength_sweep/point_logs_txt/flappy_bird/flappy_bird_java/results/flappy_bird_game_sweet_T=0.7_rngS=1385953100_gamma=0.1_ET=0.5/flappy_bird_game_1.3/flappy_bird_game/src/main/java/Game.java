/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe obstacles in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    /** Game width */
    private final int gameWidth;
    /** Game height */
    private final int gameHeight;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }
    
    /**
     * Constructs a new Game with specified dimensions.
     *
     * @param gameWidth width of the game area
     * @param gameHeight height of the game area
     */
    public Game(int gameWidth, int gameHeight) {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipe
            // This is a simplified check - in a real implementation,
            // you would want to track whether the bird has passed a pipe
            // and only increment once per pipe
            // For now, we'll just simulate passing a pipe every few frames
            
            // In a more complete implementation, this would be based on actual
            // pipe passage logic, but for this minimal version, we'll just
            // assume the bird passes a pipe occasionally
            // This is a placeholder for more complex scoring logic
            
            // Sleep briefly to control game speed
            try {
                Thread.sleep(50); // Adjust this value to change game speed
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current bird.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the current pipe.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Gets the current game width.
     *
     * @return game width
     */
    public int getGameWidth() {
        return gameWidth;
    }
    
    /**
     * Gets the current game height.
     *
     * @return game height
     */
    public int getGameHeight() {
        return gameHeight;
    }
}