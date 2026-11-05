/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if two game entities are colliding.
     * This method determines whether two entities overlap based on their positions.
     * 
     * @param entity1 First game entity to check
     * @param entity2 Second game entity to check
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
     * Checks if a bullet is colliding with a tank.
     * This specialized method handles bullet-tank collision detection.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if bullet and tank are colliding, false otherwise
     */
    public boolean isColliding(Bullet bullet, Tank tank) {
        // Simple circle-based collision detection for bullet and tank
        // Assuming tank has a circular collision shape with radius 20
        int tankRadius = 20;
        int bulletRadius = 3;
        
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        int radiusSum = tankRadius + bulletRadius;
        
        return distanceSquared <= radiusSum * radiusSum;
    }
    
    /**
     * Checks if a bullet is colliding with the game map boundaries.
     * This method handles map boundary collision detection for bullets.
     * 
     * @param bullet The bullet to check
     * @param map The game map
     * @return true if bullet is colliding with map boundaries, false otherwise
     */
    public boolean isColliding(Bullet bullet, Map map) {
        Rectangle boundaries = map.getBoundaries();
        return !boundaries.contains(bullet.getX(), bullet.getY());
    }
}