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
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                // Remove the bullet from the array
                removeBulletAt(bullets, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    // Remove the bullet from the array
                    removeBulletAt(bullets, i);
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (bullet.getX() > map.getWidth() || bullet.getX() < 0 ||
                bullet.getY() > map.getHeight() || bullet.getY() < 0) {
                // Remove the bullet from the array
                removeBulletAt(bullets, i);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple distance-based collision check
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Assuming both entities have a size of 30x30 pixels
        int tankSize = 30;
        int bulletSize = 5;
        
        // Calculate distances
        int dx = Math.abs(tankX - bulletX);
        int dy = Math.abs(tankY - bulletY);
        
        // Check if the distance is less than the sum of half sizes
        return dx < (tankSize/2 + bulletSize/2) && dy < (tankSize/2 + bulletSize/2);
    }
    
    /**
     * Removes a bullet from the array at the specified index.
     * This method shifts elements to fill the gap and sets the last element to null.
     *
     * @param bullets the array of bullets
     * @param index the index of the bullet to remove
     */
    private void removeBulletAt(Bullet[] bullets, int index) {
        // Shift elements to the left
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i+1];
        }
        // Set the last element to null
        bullets[bullets.length - 1] = null;
    }
}