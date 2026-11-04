/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** Default game width */
    private static final int GAME_WIDTH = 800;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 600;
    
    /** Default number of pipes to manage */
    private static final int MAX_PIPES = 5;
    
    /** The bird in the game */
    private Bird bird;
    
    /** Array of pipes in the game */
    private Pipe[] pipes;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes[0] = new Pipe(GAME_WIDTH);
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (int i = 0; i < pipes.length; i++) {
                if (pipes[i] != null) {
                    pipes[i].move();
                    
                    // Check if pipe is off screen
                    if (pipes[i].isOffScreen()) {
                        pipes[i] = null;
                    }
                }
            }
            
            // Generate new pipes
            generateNewPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            updateScore();
            
            // Simple delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates new pipes when needed.
     * Ensures there are always pipes on screen.
     */
    private void generateNewPipes() {
        // Find the last pipe to determine where to place the next one
        Pipe lastPipe = null;
        for (int i = pipes.length - 1; i >= 0; i--) {
            if (pipes[i] != null) {
                lastPipe = pipes[i];
                break;
            }
        }
        
        // If no pipes or last pipe is far enough, create a new one
        if (lastPipe == null || lastPipe.getXPosition() < GAME_WIDTH - 200) {
            // Find an empty slot
            for (int i = 0; i < pipes.length; i++) {
                if (pipes[i] == null) {
                    pipes[i] = new Pipe(GAME_WIDTH);
                    break;
                }
            }
        }
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     */
    private void updateScore() {
        // Check each pipe to see if bird has passed it
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null && !pipes[i].isPassedBird()) {
                // If bird has passed the pipe's x position
                if (bird.getXPosition() > pipes[i].getXPosition() + pipes[i].getPipeWidth()) {
                    pipes[i].setPassedBird(true);
                    scoreBoard.updateScore(true);
                }
            }
        }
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
     * @return current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     * 
     * @return bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the array of pipes.
     * 
     * @return array of pipes
     */
    public Pipe[] getPipes() {
        return pipes;
    }
}