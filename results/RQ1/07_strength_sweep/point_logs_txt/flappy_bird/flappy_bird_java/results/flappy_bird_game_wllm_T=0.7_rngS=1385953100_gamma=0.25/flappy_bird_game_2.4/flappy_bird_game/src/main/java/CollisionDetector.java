/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rules for detecting game collisions.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 52;
    
    /** Default gap position for pipes */
    private static final int DEFAULT_GAP_POSITION = 150;
    
    /** Width of the bird */
    private int birdWidth;
    
    /** Height of the bird */
    private int birdHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Gap position for pipes */
    private int gapPosition;

    /**
     * Constructor initializes the collision detector with default values.
     */
    public CollisionDetector() {
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.gapPosition = DEFAULT_GAP_POSITION;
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
        
        // Define bird's bounding box
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define top pipe's bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe's bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = topPipeHeight + gapSize;
        int bottomPipeBottom = 400; // Assuming screen height is 400
        
        // Check collision with top pipe
        boolean collisionWithTopPipe = 
            birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean collisionWithBottomPipe = 
            birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom;
        
        // Return true if collision detected with either pipe
        return collisionWithTopPipe || collisionWithBottomPipe;
    }
}