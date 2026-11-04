/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains the core collision detection logic without any UI dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe or with the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions.
     * @param pipes The list of pipes to check for collisions.
     * @return true if a collision occurred, false otherwise.
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's bounding box coordinates
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Get pipe's bounding box coordinates
            double pipeLeft = pipe.getXPosition();
            double pipeRight = pipe.getXPosition() + Pipe.getPipeWidth();
            double pipeTop = pipe.getTopPipeY();
            double pipeBottom = pipe.getTopPipeY() + pipe.getTopPipeHeight();
            
            // Check if bird collides with top pipe
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > pipeTop && 
                birdTop < pipeBottom) {
                return true;
            }
            
            // Get bottom pipe's bounding box coordinates
            pipeTop = pipe.getBottomPipeY();
            pipeBottom = pipe.getBottomPipeY() + pipe.getBottomPipeHeight();
            
            // Check if bird collides with bottom pipe
            if (birdRight > pipeLeft && 
                birdLeft < pipeRight && 
                birdBottom > pipeTop && 
                birdTop < pipeBottom) {
                return true;
            }
        }
        
        // Check collision with ground (y position >= 400 - bird height)
        if (bird.getYPosition() + bird.getHeight() >= 400) {
            return true;
        }
        
        // Check collision with ceiling (y position <= 0)
        if (bird.getYPosition() <= 0) {
            return true;
        }
        
        return false;
    }
}