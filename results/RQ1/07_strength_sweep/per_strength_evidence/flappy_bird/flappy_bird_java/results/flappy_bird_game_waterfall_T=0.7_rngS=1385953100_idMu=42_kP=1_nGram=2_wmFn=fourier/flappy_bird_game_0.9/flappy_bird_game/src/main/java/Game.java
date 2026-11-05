/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /**
     * Constructor initializes the game components.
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
     * This method orchestrates the game lifecycle by calling the necessary
     * methods in sequence.
     */
    public void startGame() {
        // Initialize the game state
        resetGame();
        
        // Game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one has moved off screen
            if (pipe.getXPosition() + pipe.getWidth() < 0) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                gameOver = true;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassed() && pipe.getXPosition() + pipe.getWidth() < bird.getXPosition()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
        }
    }
    
    /**
     * Resets the game state to initial conditions.
     */
    private void resetGame() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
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
     * Checks if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}