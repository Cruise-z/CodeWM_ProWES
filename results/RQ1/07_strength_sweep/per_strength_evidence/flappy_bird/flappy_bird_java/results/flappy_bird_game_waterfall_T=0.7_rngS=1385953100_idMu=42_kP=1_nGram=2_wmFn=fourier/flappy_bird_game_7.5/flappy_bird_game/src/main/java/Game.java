/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipes in the game */
    private Pipe[] pipes;
    
    /** Collision detector for handling collision checks */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Default number of pipes in the game */
    private static final int DEFAULT_PIPE_COUNT = 3;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[DEFAULT_PIPE_COUNT];
        for (int i = 0; i < DEFAULT_PIPE_COUNT; i++) {
            this.pipes[i] = new Pipe();
        }
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipes
            for (Pipe pipe : pipes) {
                pipe.move();
                
                // Generate new pipe if current one is off screen
                if (pipe.isOffScreen()) {
                    pipe.generate();
                }
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            scoreBoard.updateScore(pipes);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}