/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 34;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision occurs, false otherwise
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
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = (birdRight > topPipeLeft) &&
                                   (birdLeft < topPipeRight) &&
                                   (birdBottom > topPipeTop) &&
                                   (birdTop < topPipeBottom);
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = (birdRight > bottomPipeLeft) &&
                                      (birdLeft < bottomPipeRight) &&
                                      (birdBottom > bottomPipeTop) &&
                                      (birdTop < bottomPipeBottom);
        
        // Return true if collision occurred with either pipe
        return topPipeCollision || bottomPipeCollision;
    }
}