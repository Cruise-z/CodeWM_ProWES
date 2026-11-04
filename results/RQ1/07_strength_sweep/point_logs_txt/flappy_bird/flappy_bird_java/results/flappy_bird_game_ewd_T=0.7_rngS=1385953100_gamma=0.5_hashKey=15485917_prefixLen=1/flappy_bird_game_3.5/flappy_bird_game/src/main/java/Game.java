/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection,
 * and score updates.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The collection of pipes in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the game score. */
    private ScoreBoard scoreBoard;
    
    /** The current game status. */
    private boolean isGameOver;
    
    /** The initial x position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The gap between pipe generation. */
    private static final int PIPE_GENERATION_GAP = 200;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameOver = false;
    }

    /**
     * Starts the game loop and manages game execution.
     * This method orchestrates the game flow by updating the bird, pipes,
     * detecting collisions, and updating the score.
     */
    public void startGame() {
        // In a real game loop, this would run continuously until game over
        // For simplicity, we'll simulate a single frame update here
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.isOffScreen()) {
            pipe = new Pipe(INITIAL_PIPE_X);
        }
        
        // Check for collisions
        if (collisionDetector.detectPipeCollision(bird, pipe) || 
            collisionDetector.detectGroundOrCeilingCollision(bird)) {
            isGameOver = true;
        }
        
        // Update score if bird passes the pipe
        // Note: Simplified scoring logic - in a real game this would need more sophisticated detection
        if (!isGameOver) {
            // This is a simplified condition; actual implementation would need proper pipe passage detection
            // For now, we just check if bird passed a pipe (simplified)
            if (pipe.getXPosition() + Pipe.getPipeWidth() < 50) {
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Gets the current game status.
     * @return true if the game is over, false otherwise.
     */
    public boolean isGameOver() {
        return isGameOver;
    }

    /**
     * Gets the current score.
     * @return The current score.
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}