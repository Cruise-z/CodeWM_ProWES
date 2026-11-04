/**
 * Detects collisions between the bird and pipes or ground/ceiling in the Flappy Bird game.
 * This class contains pure rules for collision detection without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The ground level position. */
    private static final int GROUND_LEVEL = 380;
    
    /** The ceiling level position. */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if there is a collision between the bird and any pipe.
     * @param bird The bird object to check for collision.
     * @param pipe The pipe object to check for collision.
     * @return true if collision occurs, false otherwise.
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird's bounding box
        double birdLeft = 50; // Fixed x position of bird
        double birdRight = birdLeft + bird.getWidth();
        double birdTop = bird.getYPosition();
        double birdBottom = birdTop + bird.getHeight();
        
        // Get pipe's bounding boxes (top and bottom)
        double pipeLeft = pipe.getXPosition();
        double pipeRight = pipeLeft + Pipe.getPipeWidth();
        double topPipeBottom = pipe.getTopPipeHeight();
        double bottomPipeTop = pipe.getBottomPipeY();
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = (birdRight > pipeLeft) && 
                                   (birdLeft < pipeRight) && 
                                   (birdBottom > 0) && 
                                   (birdTop < topPipeBottom);
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = (birdRight > pipeLeft) && 
                                      (birdLeft < pipeRight) && 
                                      (birdBottom > bottomPipeTop) && 
                                      (birdTop < GAME_HEIGHT);
        
        return topPipeCollision || bottomPipeCollision;
    }

    /**
     * Detects if there is a collision between the bird and the ground or ceiling.
     * @param bird The bird object to check for collision.
     * @return true if collision with ground or ceiling occurs, false otherwise.
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        double birdY = bird.getYPosition();
        return (birdY >= GROUND_LEVEL) || (birdY <= CEILING_LEVEL);
    }
}