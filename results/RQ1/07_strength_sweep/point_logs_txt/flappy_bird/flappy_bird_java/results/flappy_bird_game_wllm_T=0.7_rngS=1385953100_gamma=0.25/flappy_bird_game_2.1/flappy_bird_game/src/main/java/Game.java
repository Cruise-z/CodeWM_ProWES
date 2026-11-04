/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** Default game width */
    private static final int GAME_WIDTH = 800;
    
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
     * This method initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one goes off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassedBird() && bird.getXPosition() > pipe.getXPosition() + pipe.getTopPipeHeight()) {
                pipe.setPassedBird(true);
                scoreBoard.updateScore();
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
     * Get the bird object.
     * 
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Get the pipe object.
     * 
     * @return The pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
    
    /**
     * Get the score board object.
     * 
     * @return The score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
    
    /**
     * Get the game status.
     * 
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}