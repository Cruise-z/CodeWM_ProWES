/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * This class implements pure rules for collision checking.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    /** Default width of the pipes for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Width of the bird for collision detection */
    private final int birdWidth;
    /** Height of the bird for collision detection */
    private final int birdHeight;
    /** Width of the pipes for collision detection */
    private final int pipeWidth;
    
    /**
     * Constructor for CollisionDetector class with default values.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT, DEFAULT_PIPE_WIDTH);
    }
    
    /**
     * Constructor for CollisionDetector class with custom parameters.
     * 
     * @param birdWidth Width of the bird for collision detection
     * @param birdHeight Height of the bird for collision detection
     * @param pipeWidth Width of the pipes for collision detection
     */
    public CollisionDetector(int birdWidth, int birdHeight, int pipeWidth) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
    }
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird Bird object representing the flappy bird
     * @param pipe Pipe object representing the pipe
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Check if bird's x position is within the pipe's x range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > topPipeHeight + gap) {
                return true;
            }
        }
        
        return false;
    }
}