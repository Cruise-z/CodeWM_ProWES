/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 600;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    /** Game width */
    private final int gameWidth;
    /** Game height */
    private final int gameHeight;
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructor for Game class with default dimensions.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }

    /**
     * Constructor for Game class with custom dimensions.
     *
     * @param gameWidth width of the game
     * @param gameHeight height of the game
     */
    public Game(int gameWidth, int gameHeight) {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game cycle.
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
                pipe = new Pipe();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (pipe.isPassed(bird.getXPosition())) {
                scoreBoard.updateScore();
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= gameHeight || bird.getYPosition() <= 0) {
                isRunning = false;
                break;
            }
            
            // Simulate game tick delay
            try {
                Thread.sleep(100);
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
     * Gets the bird object.
     *
     * @return bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipe object.
     *
     * @return pipe object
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

    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        bird.flap();
    }
}