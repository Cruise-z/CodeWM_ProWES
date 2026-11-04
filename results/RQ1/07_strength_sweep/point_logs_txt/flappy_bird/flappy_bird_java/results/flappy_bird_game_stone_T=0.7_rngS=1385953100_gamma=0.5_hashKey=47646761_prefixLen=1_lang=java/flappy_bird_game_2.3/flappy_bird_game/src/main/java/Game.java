/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default game speed */
    private static final int DEFAULT_GAME_SPEED = 5;
    
    /** Game speed */
    private final int gameSpeed;
    
    /**
     * Constructs a new Game with default settings.
     */
    public Game() {
        this(DEFAULT_GAME_SPEED);
    }
    
    /**
     * Constructs a new Game with specified game speed.
     *
     * @param gameSpeed The speed at which the game runs
     */
    public Game(int gameSpeed) {
        this.gameSpeed = gameSpeed;
        this.isRunning = false;
        initializeGameComponents();
    }
    
    /**
     * Initializes all game components.
     */
    private void initializeGameComponents() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * Initializes game state and begins the main game cycle.
     */
    public void startGame() {
        isRunning = true;
        System.out.println("Game started");
        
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
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird)) {
                isRunning = false;
                System.out.println("Game over! Final score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score if bird passes the pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(1000 / gameSpeed);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}