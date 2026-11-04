/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game is running */
    private boolean isRunning;
    
    /** The initial y-coordinate for the bird */
    private static final double INITIAL_BIRD_Y = 200.0;
    
    /** The initial x-coordinate for the pipe */
    private static final double INITIAL_PIPE_X = 400.0;

    /**
     * Constructs a new Game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird(INITIAL_BIRD_Y);
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }

    /**
     * Starts the game loop.
     * Continues until collision occurs.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe = new Pipe(INITIAL_PIPE_X);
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