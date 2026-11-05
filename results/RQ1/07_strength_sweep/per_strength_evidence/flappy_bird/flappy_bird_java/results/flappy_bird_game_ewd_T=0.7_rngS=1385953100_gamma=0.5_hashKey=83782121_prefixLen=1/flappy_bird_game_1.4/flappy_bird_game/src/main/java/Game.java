/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The height of the game screen. */
    private static final int SCREEN_HEIGHT = 500;
    
    /** The width of the game screen. */
    private static final int SCREEN_WIDTH = 800;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for pipe generation. */
    private int pipeGenerationCounter;

    /**
     * Initializes a new game instance with default components.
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
     * This method handles the main game cycle including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate());
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulate 1000 game ticks
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(Pipe.generate());
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes, SCREEN_HEIGHT)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score when passing pipes
            updateScoreWhenPassingPipes();
        }
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This method checks if the bird has passed a pipe and updates the score accordingly.
     */
    private void updateScoreWhenPassingPipes() {
        // Get the first pipe in the list (the one closest to the bird)
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            // If the bird has passed this pipe, increment the score
            if (firstPipe.getXPosition() + Pipe.getWidth() < 100) { // Assuming bird starts at x=100
                scoreBoard.updateScore();
            }
        }
    }
}