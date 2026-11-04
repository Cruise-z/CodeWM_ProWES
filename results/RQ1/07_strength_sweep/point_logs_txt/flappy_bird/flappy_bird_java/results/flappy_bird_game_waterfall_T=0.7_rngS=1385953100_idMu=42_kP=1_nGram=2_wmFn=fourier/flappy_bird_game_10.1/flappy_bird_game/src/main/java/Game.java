/**
 * Game class orchestrates the main game loop and manages all game entities.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision checks */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 500;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Constructor initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }
    
    /**
     * Starts the game loop.
     * This method controls the main game execution flow.
     */
    public void startGame() {
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe when current one moves off screen
            if (pipe.getXPosition() + pipe.getWidth() < 0) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
            
            // Brief pause to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the current position of the bird.
     *
     * @return bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the current position and dimensions of the pipe.
     *
     * @return pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return top pipe y position
     */
    public int getTopPipeY() {
        return pipe.getTopPipeY();
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return pipe.getBottomPipeHeight();
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return bottom pipe y position
     */
    public int getBottomPipeY() {
        return pipe.getBottomPipeY();
    }
}