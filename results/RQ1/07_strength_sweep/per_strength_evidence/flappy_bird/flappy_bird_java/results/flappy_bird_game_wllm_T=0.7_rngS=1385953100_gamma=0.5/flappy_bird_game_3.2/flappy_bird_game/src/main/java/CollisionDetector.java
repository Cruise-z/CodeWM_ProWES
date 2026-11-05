/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure collision rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** 
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = 30;  // Assuming bird width is 30 pixels
        int birdHeight = 30; // Assuming bird height is 30 pixels
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        
        // Get top and bottom pipe heights
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define pipe gap (the space between top and bottom pipe)
        int gapSize = 150; // This should match the gap size defined in Pipe.java
        
        // Check if bird's bounding box intersects with the top pipe
        boolean topPipeCollision = (
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeHeight
        );
        
        // Check if bird's bounding box intersects with the bottom pipe
        boolean bottomPipeCollision = (
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + birdHeight > topPipeHeight + gapSize
        );
        
        // Return true if either pipe collision occurred
        return topPipeCollision || bottomPipeCollision;
    }
}