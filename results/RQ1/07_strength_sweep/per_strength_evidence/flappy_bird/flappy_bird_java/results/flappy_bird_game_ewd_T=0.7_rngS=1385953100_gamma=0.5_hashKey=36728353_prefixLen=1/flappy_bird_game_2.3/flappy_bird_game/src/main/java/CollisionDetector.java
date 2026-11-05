/**
 * CollisionDetector class handles the collision detection logic between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's coordinates and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe's coordinates and dimensions
        double pipeX = pipe.getX();
        double topPipeHeight = pipe.getTopHeight();
        double bottomPipeHeight = pipe.getBottomHeight();
        int pipeWidth = pipe.getWidth();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = 
            birdX < pipeX + pipeWidth &&
            birdX + birdWidth > pipeX &&
            birdY < topPipeHeight &&
            birdY + birdHeight > 0;
            
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = 
            birdX < pipeX + pipeWidth &&
            birdX + birdWidth > pipeX &&
            birdY < 400 && // Bottom of the screen
            birdY + birdHeight > 400 - bottomPipeHeight;
            
        // Return true if either pipe has collision
        return topPipeCollision || bottomPipeCollision;
    }
}