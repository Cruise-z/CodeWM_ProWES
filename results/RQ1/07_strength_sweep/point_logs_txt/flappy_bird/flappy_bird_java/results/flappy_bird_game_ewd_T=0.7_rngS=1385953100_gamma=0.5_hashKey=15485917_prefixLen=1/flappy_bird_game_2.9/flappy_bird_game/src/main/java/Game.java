/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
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
    
    /** The game window width. */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation timing. */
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
     * This method orchestrates the game execution by updating game elements
     * and checking for collisions and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(GAME_WINDOW_WIDTH));
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulate 1000 frames for demonstration
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(GAME_WINDOW_WIDTH));
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score when passing pipes
            // In a real implementation, this would be more sophisticated
            // For now, we'll just simulate scoring every few frames
            if (i % 50 == 0 && !pipes.isEmpty()) {
                scoreBoard.updateScore();
            }
        }
    }
}