/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game over conditions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Start the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.markAsPassed();
                scoreBoard.updateScore();
            }
            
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
     * Get the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Get the bird entity.
     *
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Get the pipe obstacle.
     *
     * @return The pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Get the collision detector.
     *
     * @return The collision detector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Get the score board.
     *
     * @return The score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}