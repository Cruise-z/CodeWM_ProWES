/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game state flag indicating if the game is running */
    private boolean isRunning;
    
    /** The initial x-position for generating new pipes */
    private static final double PIPE_SPAWN_X = 800.0;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_INTERVAL = 150;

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
        pipes.add(new Pipe(PIPE_SPAWN_X));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < PIPE_SPAWN_X - PIPE_INTERVAL) {
                pipes.add(new Pipe(PIPE_SPAWN_X));
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipes
            updateScore();
            
            // Simulate game tick delay (for demonstration purposes)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the score when the bird passes through a pipe.
     * Checks if the bird has passed a pipe and increments the score accordingly.
     */
    private void updateScore() {
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            if (firstPipe.getX() + firstPipe.getWidth() < bird.getX()) {
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Checks if the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}