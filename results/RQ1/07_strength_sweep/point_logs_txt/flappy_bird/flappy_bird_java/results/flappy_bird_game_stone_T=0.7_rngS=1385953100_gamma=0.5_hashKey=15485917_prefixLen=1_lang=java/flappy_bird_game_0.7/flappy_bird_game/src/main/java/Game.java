/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird object representing the player character. */
    private Bird bird;
    
    /** The pipe object representing obstacles in the game. */
    private Pipe pipe;
    
    /** The collision detector responsible for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is currently running. */
    private boolean isRunning;
    
    /** The game window height for boundary checks. */
    private static final int GAME_HEIGHT = 400;
    
    /** The game window width for boundary checks. */
    private static final int GAME_WIDTH = 400;
    
    /** The distance from the left edge where pipes start appearing. */
    private static final int PIPE_SPAWN_X = 300;
    
    /**
     * Constructs a new Game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(PIPE_SPAWN_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, then generate a new one
            if (pipe.isOffScreen()) {
                pipe = new Pipe(PIPE_SPAWN_X);
            }
            
            // Update score if bird passes the pipe
            scoreBoard.updateScore(pipe);
            
            // Check for collisions
            if (collisionDetector.detectCollision()) {
                isRunning = false;
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= GAME_HEIGHT - bird.getHeight() || 
                bird.getYPosition() <= 0) {
                isRunning = false;
            }
            
            // Simulate game tick delay (in a real implementation this would be replaced with actual timing)
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}