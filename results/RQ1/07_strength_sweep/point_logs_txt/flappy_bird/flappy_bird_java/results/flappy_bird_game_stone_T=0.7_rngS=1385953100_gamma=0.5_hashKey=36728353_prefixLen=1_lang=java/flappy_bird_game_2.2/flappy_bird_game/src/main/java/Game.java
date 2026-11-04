/**
 * Game orchestrates the main game loop and manages the game state.
 * This class coordinates between the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird object in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The width of the game window. */
    private static final int GAME_WIDTH = 400;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation. */
    private int frameCount;
    
    /**
     * Constructs a new Game object and initializes its components.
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
     * This method runs the main game logic including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Main game loop (simplified for this example)
        // In a real implementation, this would run continuously until game over
        while (true) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                // Handle game over (in a real game, this would stop the loop)
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update the score
            scoreBoard.updateScore(pipes);
            
            // For demonstration purposes, we'll break after a few iterations
            // In a real game, this loop would continue until game over
            if (frameCount > 500) {
                System.out.println("Game ended normally. Final Score: " + scoreBoard.getScore());
                break;
            }
        }
    }
}