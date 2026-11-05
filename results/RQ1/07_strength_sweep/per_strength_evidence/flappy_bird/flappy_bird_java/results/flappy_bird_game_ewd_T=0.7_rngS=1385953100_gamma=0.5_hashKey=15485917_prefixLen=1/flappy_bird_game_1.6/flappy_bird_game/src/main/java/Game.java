/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipes in the game. */
    private Pipe[] pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** The current game state. */
    private boolean isGameOver;
    
    /** The maximum number of pipes to manage. */
    private static final int MAX_PIPES = 10;
    
    /**
     * Creates a new Game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameOver = false;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes[0] = new Pipe(400);
        
        // Game loop
        while (!isGameOver) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                if (pipe != null) {
                    pipe.move();
                }
            }
            
            // Generate new pipes
            generateNewPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isGameOver = true;
            }
            
            // Update score
            scoreBoard.updateScore(pipes);
            
            // Small delay to control game speed (in a real implementation, this would be replaced with proper timing)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates new pipes when needed.
     */
    private void generateNewPipes() {
        // Find the first null pipe slot to place a new pipe
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] == null) {
                // Place a new pipe at x=400
                pipes[i] = new Pipe(400);
                break;
            }
        }
        
        // Remove pipes that have moved off-screen
        for (int i = 0; i < MAX_PIPES; i++) {
            if (pipes[i] != null && pipes[i].getXPosition() + Pipe.getPipeWidth() < 0) {
                pipes[i] = null;
            }
        }
    }
}