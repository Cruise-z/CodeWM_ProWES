/**
 * Game orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The pipe obstacles in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /**
     * Constructor to initialize the game components.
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // In a real implementation, this would contain the game loop
        // For now, we'll just simulate a basic game flow
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe) || 
                collisionDetector.detectBoundaryCollision(bird)) {
                // Game over logic would go here
                this.isRunning = false;
            }
            
            // Update score if bird passes the pipe
            scoreBoard.updateScore(pipe);
            
            // Break the loop for this simulation
            // In a real implementation, this would be replaced with actual game loop timing
            break;
        }
    }
    
    /**
     * Flap the bird to make it jump.
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird in the game.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe in the game.
     *
     * @return the pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
}