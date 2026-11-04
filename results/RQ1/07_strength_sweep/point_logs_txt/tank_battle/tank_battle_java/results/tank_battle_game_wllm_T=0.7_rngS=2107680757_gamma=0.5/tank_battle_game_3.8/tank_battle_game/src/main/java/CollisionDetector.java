/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
    
    /**
     * Checks if a tank has collided with map boundaries.
     * 
     * @param tank The tank to check
     * @param boundaries The map boundaries
     */
    public void checkBoundaryCollision(Tank tank, Rectangle boundaries) {
        // Check if tank is outside the map boundaries
        if (tank.getX() < boundaries.x) {
            tank.setX(boundaries.x);
        }
        if (tank.getX() + tank.getWidth() > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width - tank.getWidth());
        }
        if (tank.getY() < boundaries.y) {
            tank.setY(boundaries.y);
        }
        if (tank.getY() + tank.getHeight() > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height - tank.getHeight());
        }
    }
}