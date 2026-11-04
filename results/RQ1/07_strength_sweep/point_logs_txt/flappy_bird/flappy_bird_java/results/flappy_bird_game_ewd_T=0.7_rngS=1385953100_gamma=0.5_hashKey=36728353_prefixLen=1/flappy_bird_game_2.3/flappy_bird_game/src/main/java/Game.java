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

    /**
     * Constructor to initialize the game components.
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        gameStarted = true;
        gameOver = false;
        
        // Main game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe if the current one is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collision
            if (collisionDetector.detectCollision(bird, pipe)) {
                gameOver = true;
            }
            
            // Update score if bird passes the pipe
            if (pipe.hasPassedBird(bird.getX())) {
                scoreBoard.updateScore();
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getY() >= 400 - bird.getHeight() || bird.getY() <= 0) {
                gameOver = true;
            }
            
            // Simulate game delay (for demonstration purposes)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Makes the bird flap.
     * This method is called when the player interacts with the game.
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
     * Checks if the game has started.
     *
     * @return true if the game has started, false otherwise
     */
    public boolean isGameStarted() {
        return gameStarted;
    }

    /**
     * Resets the game to its initial state.
     */
    public void resetGame() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.scoreBoard.resetScore();
        this.gameOver = false;
        this.gameStarted = false;
    }
}