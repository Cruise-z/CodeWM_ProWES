/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** The collision detector for checking game events */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game running state */
    private boolean isRunning;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 600;

    /**
     * Constructs a new Game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird(200); // Start bird at center height
        this.pipe = new Pipe(WINDOW_WIDTH); // Start pipe off-screen to the right
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }

    /**
     * Starts the game loop.
     * Continues until the game ends due to collision or other conditions.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe = new Pipe(WINDOW_WIDTH);
        }
        
        // Check for collisions
        boolean groundCollision = collisionDetector.checkGroundCollision(bird);
        boolean ceilingCollision = collisionDetector.checkCeilingCollision(bird);
        boolean pipeCollision = collisionDetector.checkPipeCollision(bird, pipe);
        
        // Update score
        boolean passedPipe = collisionDetector.checkPassPipe(bird, pipe);
        scoreBoard.updateScore(passedPipe);
        
        // Check if game should end
        if (groundCollision || ceilingCollision || pipeCollision) {
            isRunning = false;
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score of the game.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Checks if the game is still running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}