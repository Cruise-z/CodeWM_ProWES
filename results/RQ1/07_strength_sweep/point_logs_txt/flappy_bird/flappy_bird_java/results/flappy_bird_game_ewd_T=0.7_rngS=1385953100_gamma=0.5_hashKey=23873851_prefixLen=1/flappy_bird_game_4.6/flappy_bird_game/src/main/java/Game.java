/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game height */
    private static final int DEFAULT_GAME_HEIGHT = 600;
    /** Default game width */
    private static final int DEFAULT_GAME_WIDTH = 400;
    /** Default ground height */
    private static final int DEFAULT_GROUND_HEIGHT = 100;
    /** Default gravity applied to the bird */
    private static final double DEFAULT_GRAVITY = 0.5;

    /** The bird in the game */
    private final Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private final CollisionDetector collisionDetector;
    /** Score board for tracking the score */
    private final ScoreBoard scoreBoard;

    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop.
     * This method runs the main game logic including movement, collision detection,
     * and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain the main game loop
        // For now, we'll simulate a basic game cycle
        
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
            // Handle collision (in a real game, this might end the game)
            System.out.println("Collision detected!");
        }
        
        // Check if bird passed the pipe
        if (pipe.hasPassedBird(bird.getX())) {
            scoreBoard.updateScore();
        }
    }

    /**
     * Makes the bird flap.
     * This is typically called when the player presses a key or clicks.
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
}