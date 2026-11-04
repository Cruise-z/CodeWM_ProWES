/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Manager for game scores */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 500;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Height of the game window */
    private final int windowHeight;
    
    /** Width of the game window */
    private final int windowWidth;

    /**
     * Constructs a new Game with default window size.
     */
    public Game() {
        this(DEFAULT_WINDOW_HEIGHT, DEFAULT_WINDOW_WIDTH);
    }

    /**
     * Constructs a new Game with specified window size.
     *
     * @param windowHeight height of the game window
     * @param windowWidth width of the game window
     */
    public Game(int windowHeight, int windowWidth) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop simulation
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off screen
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                pipe.setPassed(true);
                scoreBoard.updateScore();
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= windowHeight - 30 || bird.getYPosition() <= 0) {
                isRunning = false;
                break;
            }
            
            // Small delay to simulate game loop timing
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the current pipe in the game.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Gets the collision detector used in the game.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board used in the game.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets the current game state.
     *
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}