/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The pipe obstacle in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The height of the game screen. */
    private static final int SCREEN_HEIGHT = 500;
    
    /** The width of the game screen. */
    private static final int SCREEN_WIDTH = 400;
    
    /** The flag indicating if the game is over. */
    private boolean isGameOver;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe(SCREEN_WIDTH);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameOver = false;
    }

    /**
     * Starts the game loop and manages the game lifecycle.
     * This method orchestrates the movement of the bird and pipe,
     * checks for collisions, and updates the score.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For this exercise, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe = new Pipe(SCREEN_WIDTH);
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe, SCREEN_HEIGHT)) {
            isGameOver = true;
        }
        
        // Update score if bird passes the pipe
        // Note: This is a simplified implementation for the exercise
        // In a real game, this would need more sophisticated logic
        // to detect when the bird actually passes through the pipe
        if (pipe.getXPosition() + Pipe.getPipeWidth() < 50) {
            scoreBoard.updateScore();
        }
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
     * Gets the current state of the game.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return isGameOver;
    }
}