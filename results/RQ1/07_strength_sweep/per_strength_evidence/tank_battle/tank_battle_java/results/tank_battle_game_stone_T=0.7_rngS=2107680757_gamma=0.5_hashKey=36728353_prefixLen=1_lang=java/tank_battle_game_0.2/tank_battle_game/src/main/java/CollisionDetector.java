/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-bullet collisions
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is within map bounds
                if (map.isInBounds(bullet.getX(), bullet.getY())) {
                    // Check collision with enemies
                    for (Tank enemy : enemies) {
                        if (enemy != null && enemy.getHealth() > 0) {
                            if (isColliding(bullet, enemy)) {
                                // Handle collision
                                enemy.setHealth(enemy.getHealth() - 10);
                                // Remove bullet after collision
                                // In a real implementation, we would mark bullet as inactive
                            }
                        }
                    }
                    
                    // Check collision with player
                    if (player != null && player.getHealth() > 0) {
                        if (isColliding(bullet, player)) {
                            // Handle collision
                            player.setHealth(player.getHealth() - 10);
                            // Remove bullet after collision
                        }
                    }
                } else {
                    // Bullet is out of bounds, remove it
                    // In a real implementation, we would mark bullet as inactive
                }
            }
        }
        
        // Check tank-tank collisions (player vs enemies)
        if (player != null && player.getHealth() > 0) {
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(player, enemy)) {
                        // Handle tank-tank collision
                        // For simplicity, we'll reduce both tanks' health
                        player.setHealth(player.getHealth() - 5);
                        enemy.setHealth(enemy.getHealth() - 5);
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple circle-based collision detection
        // For a more accurate implementation, we could use rectangle intersection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both entities have a radius of 20 for collision detection
        int radiusSum = 20 + 20;
        return distanceSquared <= radiusSum * radiusSum;
    }
}