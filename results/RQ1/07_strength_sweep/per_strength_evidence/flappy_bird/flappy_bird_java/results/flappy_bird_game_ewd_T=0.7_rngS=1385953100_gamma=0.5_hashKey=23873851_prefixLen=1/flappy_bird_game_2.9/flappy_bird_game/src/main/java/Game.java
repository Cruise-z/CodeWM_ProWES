/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 400;
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    
    /** The bird in the game */
    private final Bird bird;
    /** The pipe in the game */
    private final Pipe pipe;
    /** Collision detector for checking collisions */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private final ScoreBoard scoreBoard;
    /** Game height */
    private final int gameHeight;
    /** Game width */
    private final int gameWidth;
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector(DEFAULT_GAME_HEIGHT, DEFAULT_GAME_WIDTH);
        this.scoreBoard = new ScoreBoard();
        this.gameHeight = DEFAULT_GAME_HEIGHT;
        this.gameWidth = DEFAULT_GAME_WIDTH;
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off-screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.hasPassedBird() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                scoreBoard.updateScore();
                pipe.setPassedBird(true);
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
     * Gets the collision detector.
     *
     * @return collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }
    
    /**
     * Gets the score board.
     *
     * @return score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}