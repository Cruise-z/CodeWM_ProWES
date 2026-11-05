/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe or the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions
     * @param pipes The list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground or ceiling
        if (bird.getYPosition() < 0 || bird.getYPosition() > 400 - bird.getHeight()) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird is within the horizontal bounds of the pipe
            if (bird.getXPosition() + bird.getWidth() > pipe.getXPosition() && 
                bird.getXPosition() < pipe.getXPosition() + pipe.getWidth()) {
                
                // Check if bird is colliding with the top pipe
                if (bird.getYPosition() < pipe.getTopHeight()) {
                    return true;
                }
                
                // Check if bird is colliding with the bottom pipe
                if (bird.getYPosition() + bird.getHeight() > pipe.getBottomY()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}