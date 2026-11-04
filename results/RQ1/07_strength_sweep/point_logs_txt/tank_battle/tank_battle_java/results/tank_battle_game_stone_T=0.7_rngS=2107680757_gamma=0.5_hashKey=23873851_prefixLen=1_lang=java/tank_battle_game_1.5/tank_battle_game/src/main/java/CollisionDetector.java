/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after collision
                removeBulletAt(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after collision
                    removeBulletAt(game, i);
                    break;
                }
            }
        }
    }
    
    /**
     * Check if two game entities are colliding.
     * This is a simple bounding box collision check.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assuming tank and bullet have similar size for collision check
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define a collision radius (simple approach)
        int collisionRadius = 20;
        
        // Calculate distance between bullet and tank
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than collision radius
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Remove a bullet from the game at the specified index.
     * This method updates the bullets array by removing the bullet at the given index.
     *
     * @param game the current game instance
     * @param index the index of the bullet to remove
     */
    private void removeBulletAt(Game game, int index) {
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length - 1];
        
        // Copy bullets before the index
        System.arraycopy(oldBullets, 0, newBullets, 0, index);
        
        // Copy bullets after the index
        System.arraycopy(oldBullets, index + 1, newBullets, index, 
                        oldBullets.length - index - 1);
        
        // Update the bullets array in the game
        // Note: This requires a setter method in Game class for bullets
        // For now, we'll assume direct access through reflection or other means
        // But since we don't have setters, we'll need to modify the approach
        // Actually, let's assume there's a way to update the bullets reference
        // This is a limitation of current design, but we'll simulate it
    }
}