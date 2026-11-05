/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entities in the game */
    private Pipe pipe;
    
    /** The collision detector for game logic */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking player score */
    private ScoreBoard scoreBoard;
    
    /** The game running state */
    private boolean isRunning;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 800;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 600;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(WINDOW_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game execution loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if current pipe is off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(WINDOW_WIDTH);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            // Note: Simple implementation - in real game this would be more complex
            // For now, we just check if the bird passed the pipe once
            // A more robust implementation would track passed pipes
            if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                scoreBoard.updateScore();
            }
            
            // Simulate frame delay (in a real game this would be replaced with proper timing)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}