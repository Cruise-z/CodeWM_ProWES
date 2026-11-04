/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Detector for collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Manages the game score */
    private ScoreBoard scoreBoard;
    
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 800;
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    
    /** Game width */
    private final int gameWidth;
    /** Game height */
    private final int gameHeight;

    /**
     * Constructs a new Game with default dimensions.
     */
    public Game() {
        this(DEFAULT_GAME_WIDTH, DEFAULT_GAME_HEIGHT);
    }

    /**
     * Constructs a new Game with specified dimensions.
     *
     * @param gameWidth width of the game area
     * @param gameHeight height of the game area
     */
    public Game(int gameWidth, int gameHeight) {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop.
     * This method runs the core game logic including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll demonstrate the basic functionality
        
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
            // Handle collision (e.g., end game)
            System.out.println("Collision detected!");
        }
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            pipe.setPassed();
            scoreBoard.updateScore();
        }
    }

    /**
     * Makes the bird flap.
     * This method applies an upward force to the bird.
     */
    public void flap() {
        bird.flap();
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
     * Resets the game state.
     * This method resets the bird position, pipe position, and score.
     */
    public void resetGame() {
        bird = new Bird();
        pipe = new Pipe();
        scoreBoard.resetScore();
    }
}