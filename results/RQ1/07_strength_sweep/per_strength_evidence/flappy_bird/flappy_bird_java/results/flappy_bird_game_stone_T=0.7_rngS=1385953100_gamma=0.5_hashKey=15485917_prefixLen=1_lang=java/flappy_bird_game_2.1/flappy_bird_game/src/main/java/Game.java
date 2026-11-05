/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** The height of the game screen */
    private static final int SCREEN_HEIGHT = 500;
    
    /** The width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;

    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(SCREEN_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // In a real implementation, this would contain a game loop
        // For this exercise, we'll simulate a simple game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe = new Pipe(SCREEN_WIDTH);
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe, SCREEN_HEIGHT)) {
            isRunning = false;
        }
        
        // Update score if bird passes the pipe
        // Note: This is a simplified implementation
        // In a real game, we'd need more sophisticated logic to detect passing
        if (pipe.getXPosition() + pipe.getWidth() < 0) {
            scoreBoard.updateScore();
        }
    }

    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the current state of the game.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}