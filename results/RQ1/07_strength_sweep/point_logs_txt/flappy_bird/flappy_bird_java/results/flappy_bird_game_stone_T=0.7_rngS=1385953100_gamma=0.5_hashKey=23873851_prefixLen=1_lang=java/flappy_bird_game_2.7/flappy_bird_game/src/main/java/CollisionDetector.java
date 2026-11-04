/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @param screenWidth The width of the game screen
     * @param screenHeight The height of the game screen
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenWidth, int screenHeight) {
        // Check if bird is off screen vertically
        if (bird.getY() < 0 || bird.getY() > screenHeight) {
            return true;
        }
        
        // Check if bird is off screen horizontally (though unlikely in normal gameplay)
        if (bird.getX() < 0 || bird.getX() > screenWidth) {
            return true;
        }
        
        // Get bird dimensions (approximate as a rectangle for collision detection)
        int birdWidth = 30;
        int birdHeight = 30;
        
        // Get pipe dimensions
        int pipeX = pipe.getX();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (bird.getX() + birdWidth > pipeX && 
            bird.getX() < pipeX + pipeWidth &&
            bird.getY() < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (bird.getX() + birdWidth > pipeX && 
            bird.getX() < pipeX + pipeWidth &&
            bird.getY() + birdHeight > screenHeight - bottomPipeHeight) {
            return true;
        }
        
        return false;
    }
}