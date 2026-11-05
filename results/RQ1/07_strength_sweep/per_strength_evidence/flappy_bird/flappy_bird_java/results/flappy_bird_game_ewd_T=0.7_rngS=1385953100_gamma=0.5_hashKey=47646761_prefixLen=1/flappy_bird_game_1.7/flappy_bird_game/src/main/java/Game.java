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
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /** Default screen height */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default screen width */
    private static final int SCREEN_WIDTH = 400;
    
    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        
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
            gameOver = true;
        }
        
        // Update score if bird passes the pipe
        scoreBoard.updateScore(pipe);
    }
    
    /**
     * Gets the current game status.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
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
     * Gets the bird object.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe object.
     *
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }
}