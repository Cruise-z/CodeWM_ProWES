/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param bird the bird object to check
     * @param groundLevel the y-coordinate of the ground
     * @return true if collision occurs with the ground, false otherwise
     */
    public boolean checkGroundCollision(Bird bird, double groundLevel) {
        return bird.getYPosition() + bird.getHeight() > groundLevel;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param bird the bird object to check
     * @param ceilingLevel the y-coordinate of the ceiling
     * @return true if collision occurs with the ceiling, false otherwise
     */
    public boolean checkCeilingCollision(Bird bird, double ceilingLevel) {
        return bird.getYPosition() < ceilingLevel;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param bird the bird object to check
     * @param pipe the pipe object to check
     * @return true if collision occurs with the pipe, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, Pipe pipe) {
        // Check if bird's x position is within pipe's x range
        if (bird.getYPosition() < pipe.getTopPipeHeight() || 
            bird.getYPosition() + bird.getHeight() > pipe.getBottomPipeYPosition()) {
            // Check if bird's x position is within pipe's x range
            if (bird.getYPosition() + bird.getWidth() > pipe.getXPosition() && 
                bird.getYPosition() < pipe.getXPosition() + pipe.getWidth()) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if the bird collides with any pipe in the list.
     * 
     * @param bird the bird object to check
     * @param pipes the list of pipes to check against
     * @return true if collision occurs with any pipe, false otherwise
     */
    public boolean checkPipeCollision(Bird bird, java.util.List<Pipe> pipes) {
        for (Pipe pipe : pipes) {
            if (checkPipeCollision(bird, pipe)) {
                return true;
            }
        }
        return false;
    }
}