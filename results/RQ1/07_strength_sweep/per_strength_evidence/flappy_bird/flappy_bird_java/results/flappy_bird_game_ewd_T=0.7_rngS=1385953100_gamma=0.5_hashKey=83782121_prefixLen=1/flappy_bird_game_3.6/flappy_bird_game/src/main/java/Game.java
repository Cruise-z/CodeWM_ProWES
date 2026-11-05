/**
 * Game orchestrator that manages the core game lifecycle.
 * Coordinates between bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** Default game width */
    private static final int GAME_WIDTH = 400;

    /**
     * Constructs a new Game instance with default components.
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
     * Initializes the game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Update bird position
            bird.move();
            
            // Update pipe position
            pipe.move();
            
            // Generate new pipe when current one moves off screen
            if (pipe.getXPosition() < -pipe.getPipeWidth()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            scoreBoard.updateScore(pipe);
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= GAME_HEIGHT - 10 || bird.getYPosition() <= 0) {
                isRunning = false;
                break;
            }
            
            // Simulate frame delay (in a real game, this would be replaced with actual timing)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}