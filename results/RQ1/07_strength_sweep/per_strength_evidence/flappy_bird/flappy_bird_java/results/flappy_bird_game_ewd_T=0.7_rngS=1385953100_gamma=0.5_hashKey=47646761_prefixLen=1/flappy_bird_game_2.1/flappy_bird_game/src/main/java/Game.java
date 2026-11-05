/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** The default width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** The default height of the game window */
    private static final int WINDOW_HEIGHT = 400;

    /**
     * Constructs a new Game instance with default entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(WINDOW_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate the basic flow
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if needed
            if (pipe.getX() < -pipe.getPipeWidth()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            if (pipe.getX() + pipe.getPipeWidth() < 0) {
                scoreBoard.updateScore();
            }
            
            // Break the loop for demo purposes
            // In a real implementation, this would run until game over
            break;
        }
    }

    /**
     * Gets the bird entity.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipe obstacle.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Gets the collision detector.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the scoreboard.
     *
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets the current game status.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}