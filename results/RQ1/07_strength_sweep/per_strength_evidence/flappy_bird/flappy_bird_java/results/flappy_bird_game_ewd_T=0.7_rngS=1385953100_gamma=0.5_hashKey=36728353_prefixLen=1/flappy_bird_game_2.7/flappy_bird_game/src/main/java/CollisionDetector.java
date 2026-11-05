/**
 * CollisionDetector class handles the collision detection logic between the bird and pipes.
 * It provides methods to check if a collision has occurred in the game.
 */
public class CollisionDetector {
    
    /**
     * Detects if the bird has collided with any pipe or with the ground or ceiling.
     * 
     * @param bird the bird object to check for collisions
     * @param pipes the list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's position and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getX();
            double topHeight = pipe.getTopHeight();
            double bottomHeight = pipe.getBottomHeight();
            int pipeWidth = pipe.getWidth();
            
            // Check if bird's x position is within pipe's x boundaries
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
                // Check if bird collides with top pipe
                if (birdY < topHeight) {
                    return true;
                }
                // Check if bird collides with bottom pipe
                if (birdY + birdHeight > 600 - bottomHeight) {
                    return true;
                }
            }
        }
        
        // Check collision with ground (y > 600 - birdHeight)
        if (birdY + birdHeight > 600) {
            return true;
        }
        
        // Check collision with ceiling (y < 0)
        if (birdY < 0) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}