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
    
    /** The maximum number of pipes to manage. */
    private static final int MAX_PIPES = 10;
    
    /** The interval at which new pipes are generated. */
    private static final double PIPE_GENERATION_INTERVAL = 200.0;
    
    /** The current x-position for generating new pipes. */
    private double nextPipeXPosition;
    
    /** The game state indicating if the game is running. */
    private boolean isRunning;
    
    /**
     * Creates a new Game instance and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.nextPipeXPosition = 400.0;
        this.isRunning = false;
    }
    
    /**
     * Starts the Flappy Bird game loop.
     * This method runs the main game loop until the game ends.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            movePipes();
            
            // Generate new pipes
            generatePipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            scoreBoard.updateScore(pipes);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Moves all existing pipes to the left.
     */
    private void movePipes() {
        for (Pipe pipe : pipes) {
            if (pipe != null) {
                pipe.move();
            }
        }
    }
    
    /**
     * Generates new pipes at intervals.
     */
    private void generatePipes() {
        // Check if we need to generate a new pipe
        if (nextPipeXPosition <= 0) {
            // Find the first available slot for a new pipe
            for (int i = 0; i < MAX_PIPES; i++) {
                if (pipes[i] == null) {
                    pipes[i] = new Pipe(400.0);
                    break;
                }
            }
            nextPipeXPosition = 400.0 + PIPE_GENERATION_INTERVAL;
        } else {
            nextPipeXPosition -= 3.0; // Move the next pipe generation point
        }
    }
}