/**
 * Game class orchestrates the main game loop and manages the state of the Flappy Bird game.
 * It coordinates between different game entities and rules.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision checks */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is currently running */
    private boolean isRunning;
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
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
        this.isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, new Pipe[]{pipe})) {
                this.isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.markAsPassed();
                scoreBoard.updateScore();
            }
        }
    }
}