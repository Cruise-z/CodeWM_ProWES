/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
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
    
    /** Whether the game is running. */
    private boolean isRunning;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The gap between pipes. */
    private static final int PIPE_GAP = 150;
    
    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one goes off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(INITIAL_PIPE_X);
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassedBird() && pipe.getXPosition() + pipe.getWidth() < 0) {
                pipe.markAsPassed();
                scoreBoard.updateScore(true);
            }
            
            // Check for collision
            if (collisionDetector.detectCollision()) {
                isRunning = false;
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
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
     * Gets the bird's y-position.
     *
     * @return the bird's y-position
     */
    public double getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's x-position.
     *
     * @return the pipe's x-position
     */
    public double getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Gets the top pipe height.
     *
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the bottom pipe height.
     *
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return pipe.getBottomPipeHeight();
    }
}