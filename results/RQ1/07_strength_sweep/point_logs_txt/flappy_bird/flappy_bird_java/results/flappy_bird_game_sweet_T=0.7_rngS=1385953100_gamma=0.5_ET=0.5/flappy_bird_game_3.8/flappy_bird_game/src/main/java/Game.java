/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including initialization, updating game state,
 * and checking for game over conditions.
 */
public class Game {
    
    /** The bird object representing the player */
    private Bird bird;
    
    /** The pipe object representing obstacles */
    private Pipe pipe;
    
    /** The collision detector for checking bird-pipe collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /** Initial y position for the bird */
    private static final double INITIAL_BIRD_Y = 200.0;
    
    /** Initial x position for the pipe */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird(INITIAL_BIRD_Y);
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * This method orchestrates the game flow by repeatedly updating
     * the bird's position, moving the pipe, checking for collisions,
     * and updating the score.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one has moved off screen
        if (pipe.getXPosition() < -pipe.getWidth()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision()) {
            gameOver = true;
        }
        
        // Update score when bird passes a pipe
        if (!pipe.isPassed() && pipe.getXPosition() < 0) {
            pipe.markAsPassed();
            scoreBoard.updateScore();
        }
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
     * Makes the bird flap upward.
     * This method is called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
    }
}