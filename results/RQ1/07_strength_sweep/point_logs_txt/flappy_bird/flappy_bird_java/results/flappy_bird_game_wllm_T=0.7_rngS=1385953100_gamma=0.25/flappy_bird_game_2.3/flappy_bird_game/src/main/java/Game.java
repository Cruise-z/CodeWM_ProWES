/**
 * Game class orchestrates the Flappy Bird game.
 * It manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    /** Flag indicating if the game is running */
    private boolean isRunning;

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
     * Start the game loop.
     * This method initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if current pipe is off-screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectGroundOrCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + 50) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Get the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Get the bird entity.
     * 
     * @return bird entity
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Get the pipe entity.
     * 
     * @return pipe entity
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Get the score board.
     * 
     * @return score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Get the game width.
     * 
     * @return game width
     */
    public int getGameWidth() {
        return GAME_WIDTH;
    }

    /**
     * Get the game height.
     * 
     * @return game height
     */
    public int getGameHeight() {
        return GAME_HEIGHT;
    }

    /**
     * Check if the game is currently running.
     * 
     * @return true if game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}