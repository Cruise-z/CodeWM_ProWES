/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class contains pure rules for collision detection without any UI dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's dimensions and positions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeY = pipe.getTopPipeY();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define bird's collision box
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define top pipe collision box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeY + topPipeHeight;
        
        // Define bottom pipe collision box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = bottomPipeY;
        int bottomPipeBottom = bottomPipeY + bottomPipeHeight;
        
        // Check if bird collides with top pipe
        boolean topCollision = birdRight > topPipeLeft && 
                              birdLeft < topPipeRight && 
                              birdBottom > topPipeTop && 
                              birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomCollision = birdRight > bottomPipeLeft && 
                                 birdLeft < bottomPipeRight && 
                                 birdBottom > bottomPipeTop && 
                                 birdTop < bottomPipeBottom;
        
        // Return true if collision occurs with either pipe
        return topCollision || bottomCollision;
    }
}