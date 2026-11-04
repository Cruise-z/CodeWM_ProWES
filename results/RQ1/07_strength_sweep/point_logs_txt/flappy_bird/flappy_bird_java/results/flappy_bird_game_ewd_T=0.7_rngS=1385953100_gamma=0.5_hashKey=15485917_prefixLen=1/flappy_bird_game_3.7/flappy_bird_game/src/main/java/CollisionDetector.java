/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains pure rules for collision detection without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe or with the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions.
     * @param pipes The list of pipes to check for collisions.
     * @param gameHeight The height of the game window.
     * @return true if a collision occurred, false otherwise.
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes, int gameHeight) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() <= 0 || bird.getYPosition() + bird.getHeight() >= gameHeight) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            if (isBirdCollidingWithPipe(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Determines if the bird is colliding with a specific pipe.
     * 
     * @param bird The bird object.
     * @param pipe The pipe object to check against.
     * @return true if collision occurs, false otherwise.
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        // Get bird's bounding box
        double birdLeft = 0; // Assuming bird starts at x=0
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes (top and bottom)
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipe.getXPosition() + Pipe.getPipeWidth();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomStartY = pipeTopHeight + Pipe.getPipeGap();
        double pipeBottomHeight = 400 - pipeBottomStartY; // Assuming game height is 400
        
        // Top pipe collision check
        if (pipeRight > birdLeft && 
            pipeLeft < birdRight &&
            birdTop < pipeTopHeight) {
            return true;
        }
        
        // Bottom pipe collision check
        if (pipeRight > birdLeft && 
            pipeLeft < birdRight &&
            birdBottom > pipeBottomStartY) {
            return true;
        }
        
        return false;
    }
}