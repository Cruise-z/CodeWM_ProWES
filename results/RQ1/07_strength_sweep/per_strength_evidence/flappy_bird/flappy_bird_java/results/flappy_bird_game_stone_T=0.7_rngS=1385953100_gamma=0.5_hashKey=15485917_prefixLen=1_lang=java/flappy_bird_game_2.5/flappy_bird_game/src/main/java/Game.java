/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The current pipe obstacle */
    private Pipe pipe;
    
    /** Collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** The initial x-position of a pipe */
    private static final double INITIAL_PIPE_X_POSITION = 600.0;
    
    /** The distance between consecutive pipes */
    private static final double PIPE_SPACING = 300.0;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X_POSITION);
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
        // For now, we'll simulate a basic game flow
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Check if pipe is off screen, then generate a new one
            if (pipe.isOffScreen()) {
                pipe = new Pipe(INITIAL_PIPE_X_POSITION);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            // This is a simplified check - in a real game, you'd track
            // whether the bird has passed a pipe
            // For this implementation, we're assuming a simple pass scenario
            
            // Break after one cycle for this example
            break;
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is typically called in response to user input.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the bird's current y-position.
     *
     * @return the bird's y-position
     */
    public double getBirdYPosition() {
        return bird.getYPosition();
    }

    /**
     * Gets the pipe's x-position.
     *
     * @return the pipe's x-position
     */
    public double getPipeXPosition() {
        return pipe.getXPosition();
    }

    /**
     * Gets the top pipe height.
     *
     * @return the top pipe height
     */
    public double getTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }

    /**
     * Gets the bottom pipe y-position.
     *
     * @return the bottom pipe y-position
     */
    public double getBottomPipeYPosition() {
        return pipe.getBottomPipeYPosition();
    }
}