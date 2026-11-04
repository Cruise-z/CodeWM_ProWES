/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The game window height. */
    private static final int GAME_HEIGHT = 400;
    
    /** The game window width. */
    private static final int GAME_WIDTH = 400;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current pipe generation counter. */
    private int pipeGenerationCounter;

    /**
     * Creates a new Game instance.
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
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(GAME_WIDTH));
        
        // Game loop
        while (true) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(GAME_WIDTH));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                break; // End the game if collision occurs
            }
            
            // Update the score
            scoreBoard.updateScore(pipes, bird);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20); // Sleep for 20 milliseconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}