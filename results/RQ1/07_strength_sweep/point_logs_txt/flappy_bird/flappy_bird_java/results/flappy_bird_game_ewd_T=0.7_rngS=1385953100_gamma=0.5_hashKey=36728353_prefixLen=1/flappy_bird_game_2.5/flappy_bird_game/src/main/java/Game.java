/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entities in the game */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking player's score */
    private ScoreBoard scoreBoard;
    
    /** The game state flag */
    private boolean isGameOver;
    
    /** The initial x position for pipes */
    private static final double PIPE_INITIAL_X = 400.0;
    
    /** The gap between pipes */
    private static final double PIPE_GAP = 150.0;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(PIPE_INITIAL_X);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameOver = false;
    }

    /**
     * Starts the game loop.
     * Continues until the game is over.
     */
    public void startGame() {
        // Game loop
        while (!isGameOver) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen and generate a new one
            if (pipe.isOffScreen()) {
                pipe.generate();
                pipe = new Pipe(PIPE_INITIAL_X);
            }
            
            // Check for collisions
            if (collisionDetector.detectPipeCollision(bird, pipe) || 
                collisionDetector.detectGroundOrCeilingCollision(bird)) {
                isGameOver = true;
            }
            
            // Update score if bird passes the pipe
            // Note: Basic implementation - in real game would track passing more accurately
            if (pipe.getX() + pipe.getWidth() < bird.getX()) {
                scoreBoard.updateScore();
            }
            
            // Simulate game delay (in a real game this would be replaced by proper timing)
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}