/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;
    /** Screen width for boundary checks */
    private static final int SCREEN_WIDTH = 400;
    /** Screen height for boundary checks */
    private static final int SCREEN_HEIGHT = 600;
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructor for Game.
     * Initializes all game components.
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
     * Initializes the game state and begins the main game loop.
     */
    public void startGame() {
        // Initialize game state
        isRunning = true;
        pipe.generate(SCREEN_HEIGHT);
        
        // Main game loop
        while (isRunning) {
            // Update game state
            update();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, SCREEN_WIDTH, SCREEN_HEIGHT)) {
                isRunning = false;
                break;
            }
            
            // Update score if bird passes the pipe
            if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                scoreBoard.updateScore();
                pipe.generate(SCREEN_HEIGHT);
            }
            
            // Add delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the game state.
     * Moves the bird and pipe, and handles user input.
     */
    private void update() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check if pipe is off screen
        if (pipe.isOffScreen(SCREEN_WIDTH)) {
            pipe.generate(SCREEN_HEIGHT);
        }
    }
}