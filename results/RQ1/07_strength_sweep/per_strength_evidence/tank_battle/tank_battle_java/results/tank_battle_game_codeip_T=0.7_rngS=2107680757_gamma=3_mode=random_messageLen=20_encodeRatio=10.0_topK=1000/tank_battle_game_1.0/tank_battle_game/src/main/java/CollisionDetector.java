/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet (set to null)
                    removeBullet(bullet, bullets);
                    break; // Break inner loop as bullet is destroyed
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet (set to null)
                removeBullet(bullet, bullets);
                break; // Break inner loop as bullet is destroyed
            }
        }
    }
    
    /**
     * Checks boundary collision for a tank against map boundaries.
     * 
     * @param tank the tank to check
     * @param boundaries array containing map width and height
     */
    public void checkBoundaryCollision(Tank tank, int[] boundaries) {
        if (tank == null || boundaries == null || boundaries.length < 2) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int mapWidth = boundaries[0];
        int mapHeight = boundaries[1];
        
        // Check if tank is outside map boundaries
        if (tankX < 0 || tankX > mapWidth || tankY < 0 || tankY > mapHeight) {
            // Handle boundary collision (e.g., reset position or destroy tank)
            tank.setHealth(0); // Simple approach: destroy tank on boundary hit
        }
    }
    
    /**
     * Helper method to determine if a bullet and tank are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        // Simple collision detection: check if bullet is near tank position
        // For a more accurate implementation, use distance calculation or bounding boxes
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define collision threshold (adjustable for game balance)
        final int COLLISION_THRESHOLD = 20;
        
        // Check if bullet is within collision range of tank
        return (Math.abs(bulletX - tankX) < COLLISION_THRESHOLD && 
                Math.abs(bulletY - tankY) < COLLISION_THRESHOLD);
    }
    
    /**
     * Helper method to remove a bullet from the bullets array.
     * 
     * @param bullet the bullet to remove
     * @param bullets array of bullets
     */
    private void removeBullet(Bullet bullet, Bullet[] bullets) {
        if (bullet == null || bullets == null) {
            return;
        }
        
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}