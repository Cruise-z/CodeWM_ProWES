/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                // Remove the bullet
                removeBullet(game, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    // Remove the bullet
                    removeBullet(game, bullet);
                    break; // Break inner loop since bullet is removed
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param bullet Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet bullet) {
        // Simple bounding box collision detection
        int entityX = entity1.getX();
        int entityY = entity1.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define collision threshold (simple distance check)
        int collisionThreshold = 20;
        
        // Calculate distance between centers
        int deltaX = entityX - bulletX;
        int deltaY = entityY - bulletY;
        int distanceSquared = deltaX * deltaX + deltaY * deltaY;
        
        return distanceSquared <= collisionThreshold * collisionThreshold;
    }
    
    /**
     * Removes a bullet from the game's bullet collection.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // This method would typically interact with the game's bullet management system
        // For now, we'll leave it as a placeholder since the exact implementation
        // depends on how bullets are stored and managed in the Game class
        // In a full implementation, this would modify the bullets array in the Game class
    }
}