/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the top or bottom of the screen.
     * 
     * @param bird the bird object to check
     * @param screenHeight the height of the game screen
     * @return true if collision with screen boundaries occurs, false otherwise
     */
    public boolean checkScreenCollision(Bird bird, int screenHeight) {
        // Check collision with bottom of screen
        if (bird.getYPosition() + bird.getHeight() > screenHeight) {
            return true;
        }
        
        // Check collision with top of screen
        if (bird.getYPosition() < 0) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the bird collides with any pipe.
     * 
     * @param bird the bird object to check
     * @param pipe the pipe object to check against
     * @return true if collision occurs, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Get bird dimensions
        int birdX = 50; // Fixed X position of bird (assumed to be constant)
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        double birdY = bird.getYPosition();
        
        // Get pipe dimensions
        double pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        double topPipeHeight = pipe.getTopPipeHeight();
        double bottomPipeY = pipe.getBottomPipeY();
        
        // Check collision with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > 0 && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + birdHeight > bottomPipeY && 
            birdY < bottomPipeY + Integer.MAX_VALUE) { // Bottom pipe extends to bottom of screen
            return true;
        }
        
        return false;
    }
}