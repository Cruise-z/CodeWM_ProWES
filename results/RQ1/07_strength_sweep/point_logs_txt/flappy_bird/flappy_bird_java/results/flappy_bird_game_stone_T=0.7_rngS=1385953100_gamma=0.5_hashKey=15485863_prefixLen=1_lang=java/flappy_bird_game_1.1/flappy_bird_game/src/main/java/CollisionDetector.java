/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap size between pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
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
        int bottomPipeTop = 400 - bottomPipeHeight;
        int bottomPipeBottom = 400;
        
        // Check for collision with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                  birdLeft < topPipeRight && 
                                  birdBottom > topPipeTop && 
                                  birdTop < topPipeBottom;
        
        // Check for collision with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                     birdLeft < bottomPipeRight && 
                                     birdBottom > bottomPipeTop && 
                                     birdTop < bottomPipeBottom;
        
        // Return true if either pipe collides with the bird
        return topPipeCollision || bottomPipeCollision;
    }
}