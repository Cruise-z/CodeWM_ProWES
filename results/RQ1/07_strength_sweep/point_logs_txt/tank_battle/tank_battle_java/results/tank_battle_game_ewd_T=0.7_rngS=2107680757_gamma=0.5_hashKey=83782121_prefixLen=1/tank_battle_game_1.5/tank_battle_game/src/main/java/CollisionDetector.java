/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Removes collided bullets and reduces tank health accordingly.
     *
     * @param bullets array of bullets to check for collisions
     * @param tanks   array of tanks to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] tanks) {
        // Check each bullet against each tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue; // Skip null bullets
            
            for (Tank tank : tanks) {
                if (tank == null || tank.getHealth() <= 0) continue; // Skip dead tanks
                
                // Simple bounding box collision detection
                if (isColliding(bullet, tank)) {
                    // Reduce tank health
                    tank.setHealth(tank.getHealth() - 10);
                    
                    // Remove bullet (mark as null)
                    bullets[i] = null;
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Detects collisions between a single tank and multiple tanks.
     * Reduces health of tanks that collide with the given tank.
     *
     * @param tank  the tank to check for collisions
     * @param tanks array of tanks to check against
     */
    public void detectCollisions(Tank tank, Tank[] tanks) {
        if (tank == null || tank.getHealth() <= 0) return; // Skip if tank is null or dead
        
        // Check collision with each tank
        for (Tank otherTank : tanks) {
            if (otherTank == null || otherTank.getHealth() <= 0) continue; // Skip null or dead tanks
            
            if (isColliding(tank, otherTank)) {
                // Reduce both tanks' health
                tank.setHealth(tank.getHealth() - 5);
                otherTank.setHealth(otherTank.getHealth() - 5);
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * Removes bullets that go out of bounds.
     *
     * @param bullets array of bullets to check for boundary collisions
     * @param map     the game map with boundaries
     */
    public void detectCollisions(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Check each bullet against map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue; // Skip null bullets
            
            // Check if bullet is out of bounds
            if (bullet.getX() < 0 || bullet.getX() > mapWidth ||
                bullet.getY() < 0 || bullet.getY() > mapHeight) {
                // Remove bullet (mark as null)
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Helper method to determine if two entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        if (entity1 == null || entity2 == null) return false;
        
        // Simple bounding box collision - assuming square entities with 10x10 size
        int size = 10;
        return (Math.abs(entity1.getX() - entity2.getX()) < size) &&
               (Math.abs(entity1.getY() - entity2.getY()) < size);
    }
}