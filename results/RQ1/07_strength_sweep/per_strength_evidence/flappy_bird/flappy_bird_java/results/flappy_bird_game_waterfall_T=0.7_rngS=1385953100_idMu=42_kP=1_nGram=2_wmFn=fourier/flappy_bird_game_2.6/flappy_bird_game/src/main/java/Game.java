/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** Array of pipes in the game */
    private Pipe[] pipes;
    
    /** Collision detector for handling collision logic */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** Default number of pipes to manage */
    private static final int DEFAULT_PIPE_COUNT = 3;
    
    /** Flag to indicate if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[DEFAULT_PIPE_COUNT];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
        
        // Initialize pipes
        for (int i = 0; i < DEFAULT_PIPE_COUNT; i++) {
            this.pipes[i] = new Pipe();
        }
    }
    
    /**
     * Starts the main game loop.
     * This method controls the flow of the game by calling the necessary methods
     * in sequence to update game state and check for collisions.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game step
        
        // Move the bird
        this.bird.move();
        
        // Move pipes
        for (Pipe pipe : this.pipes) {
            pipe.move();
            
            // Generate new pipe if current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
        }
        
        // Check for collisions
        if (this.collisionDetector.detectCollision(this.bird, this.pipes)) {
            this.isRunning = false;
        }
        
        // Update score
        this.scoreBoard.updateScore(this.pipes, this.bird);
    }
    
    /**
     * Gets the current state of the game.
     * 
     * @return true if the game is still running, false if game over
     */
    public boolean isRunning() {
        return this.isRunning;
    }
    
    /**
     * Gets the current bird object in the game.
     * 
     * @return the bird object
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the current array of pipes in the game.
     * 
     * @return array of pipe objects
     */
    public Pipe[] getPipes() {
        return this.pipes;
    }
    
    /**
     * Gets the current score board.
     * 
     * @return the score board object
     */
    public ScoreBoard getScoreBoard() {
        return this.scoreBoard;
    }
}