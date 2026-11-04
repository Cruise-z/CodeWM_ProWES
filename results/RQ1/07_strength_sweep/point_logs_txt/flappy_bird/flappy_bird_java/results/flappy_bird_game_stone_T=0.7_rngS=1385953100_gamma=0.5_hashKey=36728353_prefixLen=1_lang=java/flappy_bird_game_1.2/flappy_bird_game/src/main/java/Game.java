/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** Default ground level */
    private static final int DEFAULT_GROUND_LEVEL = 500;
    /** Default ceiling level */
    private static final int DEFAULT_CEILING_LEVEL = 0;
    
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    /** Ground level for boundary checking */
    private final int groundLevel;
    /** Ceiling level for boundary checking */
    private final int ceilingLevel;

    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_GROUND_LEVEL, DEFAULT_CEILING_LEVEL);
    }

    /**
     * Constructs a new Game with specified ground and ceiling levels.
     *
     * @param groundLevel y position of the ground
     * @param ceilingLevel y position of the ceiling
     */
    public Game(int groundLevel, int ceilingLevel) {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.groundLevel = groundLevel;
        this.ceilingLevel = ceilingLevel;
    }

    /**
     * Starts the game loop.
     * This method orchestrates the game flow:
     * - Moves the bird
     * - Moves the pipe
     * - Generates a new pipe if needed
     * - Detects collisions
     * - Updates the score
     */
    public void startGame() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current pipe has moved off screen
        if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
            pipe.generate();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(
            bird.getXPosition(), 
            bird.getYPosition(), 
            pipe.getXPosition(), 
            pipe.getTopPipeY(), 
            pipe.getTopPipeHeight(), 
            pipe.getBottomPipeY(), 
            pipe.getBottomPipeHeight()
        );
        
        // Check for boundary collisions (ground or ceiling)
        boolean boundaryCollision = collisionDetector.detectBoundaryCollision(
            bird.getYPosition(), 
            groundLevel, 
            ceilingLevel
        );
        
        // If there's a collision, end the game
        if (collision || boundaryCollision) {
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Check if the bird has passed the pipe
        if (!pipe.isPassedBird() && pipe.getXPosition() + pipe.getPipeWidth() < bird.getXPosition()) {
            pipe.setPassedBird(true);
            scoreBoard.updateScore();
        }
    }
}