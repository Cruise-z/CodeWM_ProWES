/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score tracking.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking player score */
    private ScoreBoard scoreBoard;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 800;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;

    /**
     * Constructor for the Game class.
     * Initializes game components including bird, pipes, collision detector, and scoreboard.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }

    /**
     * Starts the game loop.
     * This method controls the game execution flow including updating game state,
     * handling input, and checking for game over conditions.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe());
        
        // Game loop simulation
        while (!isGameOver()) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe());
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                break; // End game on collision
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
        }
    }

    /**
     * Checks if the game is over.
     * The game is considered over when the bird collides with something.
     *
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // The game is over if collision is detected
        return collisionDetector.detectCollision(bird, pipes);
    }

    /**
     * Updates the score for pipes that have been successfully passed.
     * This method checks if the bird has passed a pipe and increments the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        // For each pipe, check if the bird has passed it
        for (Pipe pipe : pipes) {
            // If the bird has passed the pipe (bird's x is greater than pipe's x + width)
            // and we haven't incremented the score yet for this pipe
            if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                scoreBoard.updateScore();
            }
        }
    }
}