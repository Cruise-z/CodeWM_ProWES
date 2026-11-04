/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entities in the game */
    private Pipe pipe;
    
    /** The collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /** Flag indicating if the game has started */
    private boolean gameStarted;
    
    /** The initial x-position of the bird */
    private static final double BIRD_START_X = 100.0;
    
    /** The initial y-position of the bird */
    private static final double BIRD_START_Y = 250.0;
    
    /** The height of the game window */
    private static final double GAME_HEIGHT = 600.0;
    
    /**
     * Constructor for Game class.
     * Initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
        this.gameStarted = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        gameStarted = true;
        gameOver = false;
        
        // Initialize bird position
        bird.setYPosition(BIRD_START_Y);
        
        // Main game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
                scoreBoard.updateScore(); // Increment score when passing a pipe
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                gameOver = true;
            }
            
            // Check if bird hits the ground
            if (bird.getYPosition() + bird.getVelocity() > GAME_HEIGHT) {
                gameOver = true;
            }
            
            // Small delay to control game speed (simulated)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This method is called when the player triggers the flap action.
     */
    public void flap() {
        if (gameStarted && !gameOver) {
            bird.flap();
        }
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
     * Checks if the game is over.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
    
    /**
     * Resets the game to its initial state.
     */
    public void resetGame() {
        bird = new Bird();
        pipe = new Pipe();
        scoreBoard.resetScore();
        gameOver = false;
        gameStarted = false;
    }
}