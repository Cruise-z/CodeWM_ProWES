/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe obstacle in the game */
    private Pipe pipe;
    
    /** The collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing game score */
    private ScoreBoard scoreBoard;
    
    /** Indicates if the game has ended */
    private boolean gameOver;
    
    /** The initial x-coordinate for pipe generation */
    private static final double INITIAL_PIPE_X = 800.0;

    /**
     * Constructs a new Game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
    }

    /**
     * Starts the game loop.
     * Continuously updates game state until game over.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check for collision
        if (collisionDetector.detectCollision(bird, pipe)) {
            gameOver = true;
        }
        
        // Update score (in a real implementation, this would happen when bird passes a pipe)
        // For simplicity, we'll just call it once
        scoreBoard.updateScore();
    }

    /**
     * Makes the bird flap upward.
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current game status.
     * 
     * @return true if game is over, false otherwise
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
     * Gets the bird entity.
     * 
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipe obstacle.
     * 
     * @return the pipe
     */
    public Pipe getPipe() {
        return pipe;
    }
}