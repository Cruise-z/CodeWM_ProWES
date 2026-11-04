/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap position for pipe collision detection */
    private static final int PIPE_GAP_POSITION = 0;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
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
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define top pipe bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + PIPE_WIDTH;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + PIPE_WIDTH;
        int bottomPipeTop = topPipeHeight + gapSize;
        int bottomPipeBottom = bottomPipeTop + bottomPipeHeight;
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = (
            birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom
        );
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = (
            birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom
        );
        
        // Return true if collision detected with either pipe
        return topPipeCollision || bottomPipeCollision;
    }
}