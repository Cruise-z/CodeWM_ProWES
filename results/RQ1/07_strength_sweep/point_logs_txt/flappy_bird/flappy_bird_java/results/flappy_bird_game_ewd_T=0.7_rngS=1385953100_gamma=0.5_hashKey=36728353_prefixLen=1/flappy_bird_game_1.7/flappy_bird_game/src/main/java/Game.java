/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The initial x-position for pipes */
    private static final double PIPE_INITIAL_X = WINDOW_WIDTH;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;
    
    /**
     * Constructor for Game class.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
        
        // Add an initial pipe
        this.pipes.add(new Pipe(PIPE_INITIAL_X));
    }
    
    /**
     * Starts the game loop.
     * This method contains the core game logic that runs continuously.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame of gameplay
        
        // Move the bird
        bird.move();
        
        // Move pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes periodically
        frameCount++;
        if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
            pipes.add(new Pipe(PIPE_INITIAL_X));
        }
        
        // Remove pipes that are off screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            // Handle collision - in a real game this might end the game
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Update score for passed pipes
        updateScoreForPassedPipes();
    }
    
    /**
     * Updates the score for pipes that have been successfully passed by the bird.
     */
    private void updateScoreForPassedPipes() {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getX() + pipe.getWidth() < bird.getX()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
        }
    }
}