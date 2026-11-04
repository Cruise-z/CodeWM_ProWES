/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure rule logic for collision detection.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Width of the bird */
    private final int birdWidth;
    
    /** Height of the bird */
    private final int birdHeight;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Gap size between pipes */
    private final int gapSize;
    
    /**
     * Constructor for CollisionDetector class with default values.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT, DEFAULT_PIPE_WIDTH, DEFAULT_GAP_SIZE);
    }
    
    /**
     * Constructor for CollisionDetector class with custom parameters.
     *
     * @param birdWidth Width of the bird
     * @param birdHeight Height of the bird
     * @param pipeWidth Width of the pipe
     * @param gapSize Gap size between pipes
     */
    public CollisionDetector(int birdWidth, int birdHeight, int pipeWidth, int gapSize) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
        this.gapSize = gapSize;
    }
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        return false;
    }
}