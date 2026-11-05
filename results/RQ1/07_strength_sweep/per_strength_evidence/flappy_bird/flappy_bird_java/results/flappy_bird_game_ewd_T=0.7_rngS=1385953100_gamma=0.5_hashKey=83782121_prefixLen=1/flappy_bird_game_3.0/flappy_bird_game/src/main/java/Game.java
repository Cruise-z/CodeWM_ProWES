/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, updates game state, and coordinates
 * between different game entities.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacles in the game */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** The height of the game screen */
    private static final int SCREEN_HEIGHT = 500;
    
    /** The width of the game screen */
    private static final int SCREEN_WIDTH = 300;
    
    /** The game state flag */
    private boolean isRunning;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(SCREEN_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }

    /**
     * Starts the game loop and manages the game state.
     * This method controls the main game execution flow.
     */
    public void startGame() {
        // Game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Move pipe
            pipe.move();
            
            // Generate new pipe when current pipe moves off screen
            if (pipe.getX() + pipe.getWidth() < 0) {
                pipe.generate(SCREEN_WIDTH);
            }
            
            // Check for collisions
            if (collisionDetector.detectPipeCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird, SCREEN_HEIGHT)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            if (pipe.getX() + pipe.getWidth() < 0) {
                scoreBoard.updateScore(1);
            }
            
            // For demonstration purposes, we'll simulate a frame delay
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}