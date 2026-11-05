/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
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
    
    /** The ground level for collision detection */
    private static final double GROUND_LEVEL = 400.0;
    
    /** The ceiling level for collision detection */
    private static final double CEILING_LEVEL = 0.0;
    
    /** The initial x position for the pipe */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
    }

    /**
     * Starts the game loop and manages the game state.
     * This method orchestrates the core game flow including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For this exercise, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check for collisions
        if (collisionDetector.checkGroundCollision(bird, GROUND_LEVEL) ||
            collisionDetector.checkCeilingCollision(bird, CEILING_LEVEL) ||
            collisionDetector.checkPipeCollision(bird, pipe)) {
            gameOver = true;
        }
        
        // Update score if bird passes through pipe
        // Note: This is a simplified implementation
        // In a full game, we'd track when the bird actually passes through a pipe
        if (!gameOver) {
            // This is a placeholder for actual scoring logic
            // In a real game, we'd need to track when bird passes through pipe
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flapping action.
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
     * Gets the current game status.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}