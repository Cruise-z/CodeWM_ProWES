/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for bullets and tanks.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Checks for collisions between each bullet and all tanks (player and enemies).
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     * @return A 2D boolean array where collisions[i][j] indicates if bullet i collides with tank j
     */
    public boolean[][] detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Initialize result array
        boolean[][] collisions = new boolean[bullets.length][enemies.length + 1];
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (bullet != null && player != null) {
                collisions[i][enemies.length] = checkCollision(bullet, player);
            }
            
            // Check collisions with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                if (bullet != null && enemies[j] != null) {
                    collisions[i][j] = checkCollision(bullet, enemies[j]);
                }
            }
        }
        
        return collisions;
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This is a simple point-in-rectangle collision check.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean checkCollision(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank boundaries
        // For simplicity, we assume tank has a fixed size of 30x30 pixels
        int tankSize = 30;
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is within tank bounding box
        return bulletX >= tankX && 
               bulletX <= tankX + tankSize && 
               bulletY >= tankY && 
               bulletY <= tankY + tankSize;
    }
}