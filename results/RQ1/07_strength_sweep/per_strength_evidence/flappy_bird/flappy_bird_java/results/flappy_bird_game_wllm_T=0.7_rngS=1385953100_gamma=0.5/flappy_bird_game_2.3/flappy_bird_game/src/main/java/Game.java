/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 400;
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** Bird instance in the game */
    private Bird bird;
    /** Pipe instance in the game */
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
     * Starts the game loop.
     * This method controls the game flow including bird movement,
     * pipe movement/generation, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the game state
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.reset();
                pipe.generate();
                // Update score when pipe is passed
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                // Game over logic can be added here
                isRunning = false;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap.
     * This simulates the player pressing the space bar or clicking.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird's current position.
     * 
     * @return The bird's y position
     */
    public int getBirdYPosition() {
        return bird.getYPosition();
    }
    
    /**
     * Gets the pipe's current position.
     * 
     * @return The pipe's x position
     */
    public int getPipeXPosition() {
        return pipe.getXPosition();
    }
    
    /**
     * Gets the top pipe height.
     * 
     * @return The top pipe height
     */
    public int getTopPipeHeight() {
        return pipe.getTopPipeHeight();
    }
    
    /**
     * Gets the bottom pipe height.
     * 
     * @return The bottom pipe height
     */
    public int getBottomPipeHeight() {
        return pipe.getBottomPipeHeight();
    }
}