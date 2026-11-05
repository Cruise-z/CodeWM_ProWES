/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap size between pipes for collision detection */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeGap = pipe.getGap();
        
        // Define bird's bounding box
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define top pipe's bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + PIPE_WIDTH;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe's bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + PIPE_WIDTH;
        int bottomPipeTop = topPipeHeight + pipeGap;
        int bottomPipeBottom = 500; // Assuming screen height is 500
        
        // Check if bird collides with top pipe
        boolean topCollision = birdRight > topPipeLeft && 
                               birdLeft < topPipeRight && 
                               birdBottom > topPipeTop && 
                               birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomCollision = birdRight > bottomPipeLeft && 
                                  birdLeft < bottomPipeRight && 
                                  birdBottom > bottomPipeTop && 
                                  birdTop < bottomPipeBottom;
        
        // Return true if collision detected with either pipe
        return topCollision || bottomCollision;
    }
}