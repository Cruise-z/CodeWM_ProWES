/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /** 
     * Detect collisions between game entities and handle appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     * 
     * @param game Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check if bullet is within map boundaries
            if (!map.isBulletWithinBoundaries(bullet)) {
                // Remove bullet if it goes out of bounds
                removeBulletAtIndex(game, i);
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                int newHealth = player.getHealth() - 10;
                player.setHealth(newHealth);
                
                // Remove the bullet that hit the player
                removeBulletAtIndex(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    int newHealth = enemy.getHealth() - 10;
                    enemy.setHealth(newHealth);
                    
                    // Remove the bullet that hit the enemy
                    removeBulletAtIndex(game, i);
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /** 
     * Check if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param tank Tank entity to check
     * @param bullet Bullet entity to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple distance-based collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define a collision threshold (radius)
        int collisionRadius = 15;
        
        // Calculate distance between tank and bullet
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
     * @param game Game instance containing the bullets array
     * @param index Index of the bullet to remove
     */
    private void removeBulletAtIndex(Game game, int index) {
        Bullet[] oldBullets = game.getBullets();
        if (oldBullets.length <= 1) {
            // If only one bullet exists, set to empty array
            game.setBullets(new Bullet[0]);
            return;
        }
        
        // Create new array without the bullet at index
        Bullet[] newBullets = new Bullet[oldBullets.length - 1];
        System.arraycopy(oldBullets, 0, newBullets, 0, index);
        System.arraycopy(oldBullets, index + 1, newBullets, index, 
                        oldBullets.length - index - 1);
        
        game.setBullets(newBullets);
    }
}