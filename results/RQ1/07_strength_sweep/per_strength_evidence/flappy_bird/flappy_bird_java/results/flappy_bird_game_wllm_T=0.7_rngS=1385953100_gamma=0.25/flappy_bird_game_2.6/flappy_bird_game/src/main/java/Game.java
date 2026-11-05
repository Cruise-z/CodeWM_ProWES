/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the game state, coordinates between different entities,
 * and controls the game flow.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector to check for collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board to manage game score */
    private ScoreBoard scoreBoard;
    
    /** Flag to indicate if the game is running */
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
        
        // Initialize pipe
        pipe.generate();
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe has moved off-screen, generate new pipe
            if (pipe.getXPosition() < -50) {
                pipe.generate();
                // Update score when pipe is passed
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic can be added here if needed
    }

    /**
     * Get the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Get the bird entity.
     *
     * @return bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Get the pipe obstacle.
     *
     * @return pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Get the collision detector.
     *
     * @return collision detector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Get the score board.
     *
     * @return score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Make the bird flap.
     * This method triggers the bird's flap action.
     */
    public void flap() {
        bird.flap();
    }
}