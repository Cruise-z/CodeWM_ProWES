/**
 * CollisionDetector class handles the collision detection logic between the bird and pipes.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or the ground/floor.
     * 
     * @param bird the bird object
     * @param pipes list of pipe objects
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getY() + bird.getHeight() > 600) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < 0) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird is within pipe's horizontal range
            if (bird.getX() + bird.getWidth() > pipe.getX() && 
                bird.getX() < pipe.getX() + pipe.getWidth()) {
                
                // Check if bird collides with top pipe
                if (bird.getY() < pipe.getTopHeight()) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (bird.getY() + bird.getHeight() > 600 - pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}