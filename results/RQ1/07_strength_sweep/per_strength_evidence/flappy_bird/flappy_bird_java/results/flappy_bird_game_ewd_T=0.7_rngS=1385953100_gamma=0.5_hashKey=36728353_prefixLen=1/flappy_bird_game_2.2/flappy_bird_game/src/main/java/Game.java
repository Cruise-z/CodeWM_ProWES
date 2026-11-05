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
    
    /** The game running state */
    private boolean isRunning;
    
    /** The game window height */
    private static final int GAME_HEIGHT = 600;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = 550;

    /**
     * Constructor for the Game class.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
    }

    /**
     * Starts the game loop.
     * Continuously updates game state until the game ends.
     */
    public void startGame() {
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate new pipe if current pipe is off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipe)) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes the pipe
            // Note: Simple implementation - in real game this would be more complex
            // For now we just check if the bird passed the pipe once
            if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                scoreBoard.updateScore();
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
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
     * Gets the bird object.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the pipe object.
     *
     * @return the pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }

    /**
     * Makes the bird flap.
     */
    public void flap() {
        bird.flap();
    }
}