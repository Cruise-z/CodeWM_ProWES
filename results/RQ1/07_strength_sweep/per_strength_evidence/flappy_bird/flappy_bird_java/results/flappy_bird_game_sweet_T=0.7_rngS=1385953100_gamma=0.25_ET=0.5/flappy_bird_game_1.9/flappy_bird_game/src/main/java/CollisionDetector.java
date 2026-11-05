/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains pure rules for collision detection without any UI dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's dimensions and positions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeY = pipe.getTopPipeY();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define bird's bounding box
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define top pipe's bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = topPipeY;
        int topPipeBottom = topPipeY + topPipeHeight;
        
        // Define bottom pipe's bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = bottomPipeY;
        int bottomPipeBottom = bottomPipeY + bottomPipeHeight;
        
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
        
        // Return true if collision occurred with either pipe
        return topPipeCollision || bottomPipeCollision;
    }
}