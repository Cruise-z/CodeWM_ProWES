/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @param groundY the y-coordinate of the ground level
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes, double groundY) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() + bird.getHeight() >= groundY) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Get pipe boundaries
            double pipeX = pipe.getXPosition();
            double pipeTopHeight = pipe.getTopPipeHeight();
            double pipeTopEdge = pipe.getTopPipeTopEdge();
            double pipeBottomEdge = pipe.getBottomPipeTopEdge();
            int pipeWidth = pipe.getPipeWidth();
            
            // Calculate bird boundaries
            double birdLeft = 0; // Bird is always at x=0
            double birdRight = birdLeft + bird.getWidth();
            double birdTop = bird.getYPosition();
            double birdBottom = birdTop + bird.getHeight();
            
            // Calculate pipe boundaries
            double pipeLeft = pipeX;
            double pipeRight = pipeX + pipeWidth;
            
            // Check if bird's rectangle intersects with pipe rectangles
            // Top pipe collision
            if (pipeLeft < birdRight && 
                pipeRight > birdLeft && 
                pipeTopEdge < birdBottom && 
                pipeTopEdge + pipeTopHeight > birdTop) {
                return true;
            }
            
            // Bottom pipe collision
            if (pipeLeft < birdRight && 
                pipeRight > birdLeft && 
                pipeBottomEdge < birdBottom && 
                pipeBottomEdge + (groundY - pipeBottomEdge) > birdTop) {
                return true;
            }
        }
        
        return false;
    }
}