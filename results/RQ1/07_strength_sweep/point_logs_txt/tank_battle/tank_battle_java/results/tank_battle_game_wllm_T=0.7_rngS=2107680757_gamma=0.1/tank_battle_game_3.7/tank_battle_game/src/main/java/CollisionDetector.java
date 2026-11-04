/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between bullets and tanks, and removes bullets
     * that go out of bounds.
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     * @param map the game map to check boundaries
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    // Handle collision with player
                    player.setHealth(player.getHealth() - 10); // Reduce player health
                    bullets[i] = null; // Remove bullet
                    continue;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullet, enemies[j])) {
                        // Handle collision with enemy
                        enemies[j].setHealth(enemies[j].getHealth() - 10); // Reduce enemy health
                        bullets[i] = null; // Remove bullet
                        break;
                    }
                }
                
                // Check if bullet is out of bounds
                if (!map.isBulletInBounds(bullet)) {
                    bullets[i] = null; // Remove bullet
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This is a simple implementation assuming collision occurs when bullet and tank
     * occupy the same position.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection - check if bullet and tank have the same coordinates
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}