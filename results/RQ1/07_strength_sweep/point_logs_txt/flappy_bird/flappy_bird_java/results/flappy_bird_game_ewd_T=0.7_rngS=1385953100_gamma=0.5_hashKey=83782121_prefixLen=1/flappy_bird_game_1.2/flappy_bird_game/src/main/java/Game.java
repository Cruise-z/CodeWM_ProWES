/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class handles the coordination between the bird, pipes, collision detection,
 * and score management.
 */
public class Game {
    
    /** The bird object representing the player character */
    private Bird bird;
    
    /** Array of pipe objects representing obstacles */
    private Pipe[] pipes;
    
    /** Collision detector for checking collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing and updating the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is currently running */
    private boolean isRunning;
    
    /** Default number of pipes to manage */
    private static final int PIPE_COUNT = 3;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[PIPE_COUNT];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        
        // Initialize pipes
        for (int i = 0; i < PIPE_COUNT; i++) {
            pipes[i] = new Pipe(400 + i * 200); // Space pipes apart
        }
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
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes when needed
            generateNewPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            scoreBoard.updateScore(pipes, bird);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates new pipes when existing pipes move off-screen.
     */
    private void generateNewPipes() {
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i].getX() < -pipes[i].getWidth()) {
                pipes[i] = new Pipe(400);
            }
        }
    }
}