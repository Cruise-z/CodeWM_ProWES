/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.takeDamage(10); // Example damage
                    // In a real implementation, we might remove the bullet here
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce player health, remove bullet)
                player.takeDamage(10); // Example damage
                // In a real implementation, we might remove the bullet here
            }
        }
    }
    
    /**
     * Detects boundary collisions between a tank and the map.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map to check against
     */
    public void detectBoundaryCollision(Tank tank, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Get tank boundaries
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            tank.getWidth(), 
            tank.getHeight()
        );
        
        // Check if tank is outside map boundaries
        if (!boundaries.contains(tankBounds)) {
            // Handle boundary collision (e.g., prevent movement outside bounds)
            adjustPositionToBoundary(tank, boundaries);
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        java.awt.Rectangle bounds1 = entity1.getBounds();
        java.awt.Rectangle bounds2 = entity2.getBounds();
        
        return bounds1.intersects(bounds2);
    }
    
    /**
     * Adjusts tank position to stay within map boundaries.
     * 
     * @param tank The tank to adjust
     * @param boundaries The map boundaries
     */
    private void adjustPositionToBoundary(Tank tank, java.awt.Rectangle boundaries) {
        int newX = tank.getX();
        int newY = tank.getY();
        
        // Adjust x position if outside boundaries
        if (newX < boundaries.x) {
            newX = boundaries.x;
        } else if (newX + tank.getWidth() > boundaries.x + boundaries.width) {
            newX = boundaries.x + boundaries.width - tank.getWidth();
        }
        
        // Adjust y position if outside boundaries
        if (newY < boundaries.y) {
            newY = boundaries.y;
        } else if (newY + tank.getHeight() > boundaries.y + boundaries.height) {
            newY = boundaries.y + boundaries.height - tank.getHeight();
        }
        
        // Update tank position (this would require a setter method in Tank class)
        // Since we don't have direct access to tank's internal state,
        // in a real implementation, we'd need a way to modify tank position
        // For now, we'll assume the tank can adjust its own position
    }
}