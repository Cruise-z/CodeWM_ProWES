/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** Default game window height */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default game window width */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Bird entity in the game */
    private final Bird bird;
    
    /** Pipe obstacles in the game */
    private final Pipe pipe;
    
    /** Collision detector for game objects */
    private final CollisionDetector collisionDetector;
    
    /** Score board for tracking player's score */
    private final ScoreBoard scoreBoard;
    
    /** Game window height */
    private final int windowHeight;
    
    /** Game window width */
    private final int windowWidth;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }
    
    /**
     * Constructs a new Game with specified window dimensions.
     *
     * @param windowHeight Height of the game window
     * @param windowWidth Width of the game window
     */
    public Game(int windowHeight, int windowWidth) {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes game state and begins the game cycle.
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
                pipe.generate(300); // Generate a new pipe with default height
            }
            
            // Check if bird has passed the pipe
            if (pipe.checkPassed(bird.getXPosition())) {
                scoreBoard.updateScore();
            }
            
            // Detect collisions
            boolean collision = collisionDetector.detectCollision(
                bird.getXPosition(), 
                bird.getYPosition(),
                pipe.getXPosition(),
                pipe.getTopPipeHeight(),
                pipe.getBottomPipeHeight(),
                pipe.getTopPipeY(),
                pipe.getBottomPipeY()
            );
            
            // Detect boundary collisions (ground or ceiling)
            boolean boundaryCollision = collisionDetector.detectBoundaryCollision(
                bird.getYPosition(), 
                windowHeight
            );
            
            // End game if collision occurs
            if (collision || boundaryCollision) {
                isRunning = false;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap (jump).
     * Triggers the bird's flap action.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     *
     * @return Current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Checks if the game is currently running.
     *
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}