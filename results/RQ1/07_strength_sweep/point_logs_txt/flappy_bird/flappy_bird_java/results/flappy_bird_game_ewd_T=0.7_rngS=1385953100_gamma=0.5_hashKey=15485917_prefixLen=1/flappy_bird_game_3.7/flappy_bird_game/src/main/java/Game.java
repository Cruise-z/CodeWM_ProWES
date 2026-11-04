/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection,
 * and score updates.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The width of the game window. */
    private static final int GAME_WIDTH = 400;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = GAME_WIDTH;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for tracking pipe generation. */
    private int pipeGenerationCounter;

    /**
     * Creates a new Game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
    }

    /**
     * Starts the game loop.
     * This method orchestrates the game flow by updating the bird, pipes,
     * checking collisions, and updating the score.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulating game ticks for demonstration
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes, GAME_HEIGHT)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
        }
    }
    
    /**
     * Updates the score for pipes that the bird has passed through.
     * This method checks each pipe to see if it has been passed by the bird
     * and increments the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        for (Pipe pipe : pipes) {
            // Simple check if bird passed the pipe
            // In a real implementation, this would need more precise logic
            if (pipe.getXPosition() + Pipe.getPipeWidth() < 0) {
                scoreBoard.updateScore();
            }
        }
    }
}