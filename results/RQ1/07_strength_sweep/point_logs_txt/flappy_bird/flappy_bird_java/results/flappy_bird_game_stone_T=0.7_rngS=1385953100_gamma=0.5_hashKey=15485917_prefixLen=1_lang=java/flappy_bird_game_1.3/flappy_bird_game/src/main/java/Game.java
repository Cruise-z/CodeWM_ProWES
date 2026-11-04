/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game state, bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipe obstacles in the game. */
    private Pipe pipe;
    
    /** Detector for collisions between bird and pipes. */
    private CollisionDetector collisionDetector;
    
    /** Manager for the game score. */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running. */
    private boolean isRunning;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current distance traveled by the bird. */
    private int distanceTraveled;
    
    /**
     * Constructs a new Game object.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.distanceTraveled = 0;
    }
    
    /**
     * Starts the Flappy Bird game.
     * Initializes the game state and begins the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when needed
            if (distanceTraveled % PIPE_GENERATION_INTERVAL == 0) {
                pipe = new Pipe(INITIAL_PIPE_X);
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes a pipe
            scoreBoard.updateScore(pipe);
            
            // Increment distance traveled
            distanceTraveled++;
            
            // Break the loop if pipe goes off screen
            if (pipe.isOffScreen()) {
                pipe = new Pipe(INITIAL_PIPE_X);
            }
            
            // Simulate game tick delay (for demonstration purposes)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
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
     * Checks if the game is currently running.
     * 
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
}