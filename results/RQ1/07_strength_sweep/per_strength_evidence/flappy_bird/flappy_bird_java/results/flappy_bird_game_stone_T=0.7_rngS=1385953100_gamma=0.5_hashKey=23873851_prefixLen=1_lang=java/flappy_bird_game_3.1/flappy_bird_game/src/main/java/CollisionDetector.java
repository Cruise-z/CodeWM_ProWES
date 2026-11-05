/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getX();
        int birdY = bird.getY();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getX();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        boolean topPipeCollision = birdX + birdWidth > pipeX && 
                                   birdX < pipeX + pipeWidth && 
                                   birdY < topPipeHeight;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdX + birdWidth > pipeX && 
                                      birdX < pipeX + pipeWidth && 
                                      birdY + birdHeight > topPipeHeight + gapSize;
        
        // Return true if either pipe collision occurred
        return topPipeCollision || bottomPipeCollision;
    }
}