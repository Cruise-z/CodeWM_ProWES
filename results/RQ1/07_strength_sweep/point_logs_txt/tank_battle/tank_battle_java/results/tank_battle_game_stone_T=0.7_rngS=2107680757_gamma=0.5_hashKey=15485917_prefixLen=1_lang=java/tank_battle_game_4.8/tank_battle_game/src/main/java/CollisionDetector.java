/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player     the player tank
     * @param enemies    array of enemy tanks
     * @param bullets    array of bullets
     * @param map        the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                if (isColliding(player, enemy)) {
                    // Handle player-enemy collision
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
        
        // Check bullet collisions
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check bullet-map boundary collision
                if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                    // Remove bullet when it goes out of bounds
                    // In a real implementation, we'd need a mechanism to remove bullets
                    continue;
                }
                
                // Check bullet-enemy collisions
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.isAlive()) {
                        if (isColliding(bullet, enemy)) {
                            // Handle bullet-enemy collision
                            enemy.setHealth(enemy.getHealth() - 20);
                            // In a real implementation, we'd remove the bullet here
                        }
                    }
                }
                
                // Check bullet-player collision
                if (player.isAlive() && isColliding(bullet, player)) {
                    // Handle bullet-player collision
                    player.setHealth(player.getHealth() - 15);
                    // In a real implementation, we'd remove the bullet here
                }
            }
        }
    }
    
    /**
     * Check if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangle collision detection
        // Assuming entities have getX(), getY(), getWidth(), and getHeight() methods
        // Since we don't have these methods in current implementation, we'll use approximate collision
        // based on distance between centers
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define a collision threshold (simplified for this example)
        int collisionThreshold = 20;
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision threshold to avoid sqrt calculation
        return distanceSquared <= collisionThreshold * collisionThreshold;
    }
}