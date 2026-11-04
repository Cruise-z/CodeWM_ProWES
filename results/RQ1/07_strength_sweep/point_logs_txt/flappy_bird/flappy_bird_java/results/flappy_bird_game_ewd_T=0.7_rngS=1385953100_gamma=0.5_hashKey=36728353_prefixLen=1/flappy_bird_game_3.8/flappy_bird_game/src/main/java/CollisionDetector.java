/**
 * CollisionDetector class handles the collision detection logic between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird collides with any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipe the pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe's position and dimensions
        double pipeX = pipe.getX();
        double topPipeHeight = pipe.getTopHeight();
        double bottomPipeHeight = pipe.getBottomHeight();
        int pipeWidth = pipe.getWidth();
        int gap = pipe.getGap();
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = 
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight;
            
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = 
            birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > 600 - bottomPipeHeight;
            
        return topPipeCollision || bottomPipeCollision;
    }
}