/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipe in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is currently running. */
    private boolean isRunning;
    
    /** The interval at which pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation. */
    private int frameCount;
    
    /**
     * Constructs a new Game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = null;
        this.collisionDetector = null;
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.frameCount = 0;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe if it exists
            if (pipe != null) {
                pipe.move();
            }
            
            // Generate new pipe at intervals
            frameCount++;
            if (frameCount >= PIPE_GENERATION_INTERVAL) {
                pipe = Pipe.generate(400.0);
                frameCount = 0;
            }
            
            // Check for collisions if pipe exists
            if (pipe != null) {
                collisionDetector = new CollisionDetector(bird, pipe);
                if (collisionDetector.detectCollision()) {
                    isRunning = false;
                    break;
                }
                
                // Update score when bird passes pipe
                scoreBoard.updateScore(pipe);
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}