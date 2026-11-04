/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @param screenWidth the width of the screen
     * @param screenHeight the height of the screen
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenWidth, int screenHeight) {
        // Get bird position
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Bird dimensions (approximate)
        int birdWidth = 30;
        int birdHeight = 30;
        
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + birdWidth > pipe.getX() && birdX < pipe.getX() + pipe.getWidth()) {
            
            // Check if bird collides with top pipe
            if (birdY < pipe.getTopHeight()) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > pipe.getBottomY(screenHeight)) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + birdHeight >= screenHeight) {
            return true;
        }
        
        return false;
    }
}