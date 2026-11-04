/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the pipe for collision detection */
    private static final int PIPE_HEIGHT = 500;
    
    /** Default width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 80;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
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
        
        // Define collision boundaries for the bird
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define collision boundaries for the top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + PIPE_WIDTH;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define collision boundaries for the bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + PIPE_WIDTH;
        int bottomPipeTop = topPipeHeight + gapSize;
        int bottomPipeBottom = PIPE_HEIGHT;
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if collision occurs with either pipe
        return topPipeCollision || bottomPipeCollision;
    }
}