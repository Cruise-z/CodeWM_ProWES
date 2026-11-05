/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** The game running state */
    private boolean isRunning;
    
    /** The initial x position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < INITIAL_PIPE_X - PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipes
            updateScore();
            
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
     * Updates the score when the bird passes through a pipe.
     * Currently, this method checks if the bird has passed any pipe
     * and increments the score accordingly.
     */
    private void updateScore() {
        // For simplicity, we assume the bird passes the first pipe in the list
        // In a real implementation, this would be more sophisticated
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            if (firstPipe.getX() + firstPipe.getWidth() < bird.getX()) {
                scoreBoard.updateScore();
            }
        }
    }
}