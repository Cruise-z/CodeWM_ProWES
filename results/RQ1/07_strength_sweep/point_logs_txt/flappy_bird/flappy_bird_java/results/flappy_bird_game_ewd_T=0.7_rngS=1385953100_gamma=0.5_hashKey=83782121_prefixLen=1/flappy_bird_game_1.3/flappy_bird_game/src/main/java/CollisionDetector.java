/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird the bird object to check collision for
     * @param pipes the list of pipes to check against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's bounding box coordinates
        double birdLeft = 100; // Assuming fixed x position for bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Get pipe's bounding box coordinates
            double pipeLeft = pipe.getXPosition();
            double pipeRight = pipe.getXPosition() + Pipe.getWidth();
            double pipeTop = 0;
            double pipeBottom = pipe.getTopHeight();
            
            // Check if bird collides with top pipe
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > pipeTop && 
                birdTop < pipeBottom) {
                return true;
            }
            
            // Calculate bottom pipe's coordinates
            double bottomPipeTop = pipe.getTopHeight() + Pipe.getGap();
            double bottomPipeBottom = 400; // Assuming screen height is 400
            
            // Check if bird collides with bottom pipe
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > bottomPipeTop && 
                birdTop < bottomPipeBottom) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() < 0 || bird.getYPosition() + bird.getHeight() > 400) {
            return true;
        }
        
        return false;
    }
}