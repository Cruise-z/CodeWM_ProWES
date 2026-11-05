/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10); // Reduce player health
                // Remove the bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    // Remove the bullet
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isBulletWithinBounds(bullet)) {
                // Remove the bullet
                removeBullet(game, i);
            }
        }
        
        // Check if tanks go out of bounds
        if (player != null && !map.isWithinBounds(player.getX(), player.getY())) {
            player.setHealth(0); // Player dies if out of bounds
        }
        
        for (Tank enemy : enemies) {
            if (enemy != null && !map.isWithinBounds(enemy.getX(), enemy.getY())) {
                enemy.setHealth(0); // Enemy dies if out of bounds
            }
        }
    }
    
    /**
     * Checks if two game entities (tank and bullet) are colliding.
     * 
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple distance-based collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate squared distance to avoid sqrt operation
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank radius is 15 and bullet radius is 5
        // Collision occurs if distance is less than sum of radii (20)
        return distanceSquared <= 400; // 20 * 20
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This method assumes the Game class has a way to modify the bullets array
        // In a real implementation, we would need to properly handle array modification
        // For now, we'll leave it as a placeholder since the exact mechanism depends on Game class implementation
        // The actual removal logic should be implemented in the Game class itself
    }
}