/**
 * Game class orchestrates the game flow for the Flappy Bird game.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** Collision detector to check for collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board to track the player's score */
    private ScoreBoard scoreBoard;
    
    /** Height of the game window */
    private static final int WINDOW_HEIGHT = 500;
    
    /** Width of the game window */
    private static final int WINDOW_WIDTH = 400;
    
    /** Flag to indicate if the game is running */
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
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipe.generate(WINDOW_HEIGHT);
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one moves off screen
            if (pipe.getXPosition() + pipe.getPipeWidth() < 0) {
                pipe.generate(WINDOW_HEIGHT);
                scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe, WINDOW_HEIGHT)) {
                isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic can be added here if needed
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Makes the bird flap.
     * This method is called when the player triggers the flap action.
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
     * Gets the bird object.
     *
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipe object.
     *
     * @return The pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
}