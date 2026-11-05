/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rules for detecting game collisions.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 400;
    
    /** Width of the bird */
    private int birdWidth;
    
    /** Height of the bird */
    private int birdHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Height of the game window */
    private int windowHeight;

    /**
     * Constructor initializes the collision detector with default values.
     */
    public CollisionDetector() {
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
    }

    /**
     * Detect collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is within the pipe's horizontal range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird hits top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird hits bottom pipe
            if (birdY + birdHeight > topPipeHeight + gapSize) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= windowHeight) {
            return true;
        }
        
        return false;
    }
}