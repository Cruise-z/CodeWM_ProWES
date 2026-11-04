/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_WIDTH = 400;
    /** Default game height */
    private static final int DEFAULT_HEIGHT = 600;
    
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entities in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    /** Game width */
    private final int width;
    /** Game height */
    private final int height;
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructs a new Game with specified dimensions.
     *
     * @param width game width
     * @param height game height
     */
    public Game(int width, int height) {
        this.width = width;
        this.height = height;
        this.isRunning = false;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= height - 24 || bird.getYPosition() <= 0) {
                isRunning = false;
                break;
            }
            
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
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the bird entity.
     *
     * @return bird entity
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipe entity.
     *
     * @return pipe entity
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Gets the score board.
     *
     * @return score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets the collision detector.
     *
     * @return collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
}