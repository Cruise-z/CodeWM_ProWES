/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_WIDTH = 600;
    /** Default game height */
    private static final int DEFAULT_HEIGHT = 600;
    
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private ScoreBoard scoreBoard;
    
    /** Game width */
    private final int width;
    /** Game height */
    private final int height;
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructor for Game class.
     * Initializes game components with default values.
     */
    public Game() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructor for Game class with custom dimensions.
     *
     * @param width game width
     * @param height game height
     */
    public Game(int width, int height) {
        this.width = width;
        this.height = height;
        this.isRunning = false;
        initializeGame();
    }

    /**
     * Initializes the game components.
     * Creates instances of Bird, Pipe, CollisionDetector, and ScoreBoard.
     */
    private void initializeGame() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game.
     * Initializes the game state and begins the game loop.
     */
    public void startGame() {
        isRunning = true;
        // In a real implementation, this would contain the main game loop
        // For now, we'll just simulate a simple game interaction
        simulateGameStep();
    }

    /**
     * Simulates a single step in the game.
     * Updates bird position, moves pipe, checks for collisions, and updates score.
     */
    private void simulateGameStep() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe = new Pipe();
        }
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            pipe.setPassed();
            scoreBoard.updateScore();
        }
    }

    /**
     * Gets the current bird in the game.
     *
     * @return bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the current pipe in the game.
     *
     * @return pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Gets the collision detector.
     *
     * @return collision detector object
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board.
     *
     * @return score board object
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets the current game width.
     *
     * @return game width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the current game height.
     *
     * @return game height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Checks if the game is currently running.
     *
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }

    /**
     * Makes the bird flap.
     * Calls the flap method on the bird object.
     */
    public void flap() {
        bird.flap();
    }
}