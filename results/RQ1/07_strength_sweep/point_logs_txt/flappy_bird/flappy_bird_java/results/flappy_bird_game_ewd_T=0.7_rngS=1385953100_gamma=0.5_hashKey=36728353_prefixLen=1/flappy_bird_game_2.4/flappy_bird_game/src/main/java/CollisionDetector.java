/**
 * CollisionDetector class handles the collision detection logic between the bird and pipes.
 * It checks for collisions with the top and bottom pipes as well as the ground and ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The ground level */
    private static final int GROUND_LEVEL = 550;

    /**
     * Detects if the bird has collided with any pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipes the list of pipes
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird's position and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Check collision with ground or ceiling
        if (birdY + birdHeight > GROUND_LEVEL || birdY < 0) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getX();
            double topHeight = pipe.getTopHeight();
            double bottomHeight = pipe.getBottomHeight();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + birdWidth > pipeX && birdX < pipeX + pipe.getWidth()) {
                // Check collision with top pipe
                if (birdY < topHeight) {
                    return true;
                }
                // Check collision with bottom pipe
                if (birdY + birdHeight > WINDOW_HEIGHT - bottomHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}