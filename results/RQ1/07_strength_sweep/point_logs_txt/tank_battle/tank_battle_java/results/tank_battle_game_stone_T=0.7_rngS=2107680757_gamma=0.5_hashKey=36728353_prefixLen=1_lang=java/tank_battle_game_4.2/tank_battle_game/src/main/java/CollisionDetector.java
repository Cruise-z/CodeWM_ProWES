/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check player-tank collisions
        checkTankCollisions(player, enemies, boundaries);
        
        // Check bullet collisions
        checkBulletCollisions(player, enemies, bullets, boundaries);
    }
    
    /**
     * Checks for collisions between tanks and map boundaries.
     * 
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param boundaries the map boundaries
     */
    private void checkTankCollisions(Tank player, Tank[] enemies, Map.Rectangle boundaries) {
        // Check player tank against boundaries
        if (player.getX() < boundaries.getX()) {
            player.setHealth(0);
        } else if (player.getX() + player.getWidth() > boundaries.getX() + boundaries.getWidth()) {
            player.setHealth(0);
        }
        
        if (player.getY() < boundaries.getY()) {
            player.setHealth(0);
        } else if (player.getY() + player.getHeight() > boundaries.getY() + boundaries.getHeight()) {
            player.setHealth(0);
        }
        
        // Check enemy tanks against boundaries
        for (Tank enemy : enemies) {
            if (enemy.getX() < boundaries.getX()) {
                enemy.setHealth(0);
            } else if (enemy.getX() + enemy.getWidth() > boundaries.getX() + boundaries.getWidth()) {
                enemy.setHealth(0);
            }
            
            if (enemy.getY() < boundaries.getY()) {
                enemy.setHealth(0);
            } else if (enemy.getY() + enemy.getHeight() > boundaries.getY() + boundaries.getHeight()) {
                enemy.setHealth(0);
            }
        }
    }
    
    /**
     * Checks for bullet collisions with tanks and map boundaries.
     * 
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param boundaries the map boundaries
     */
    private void checkBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map.Rectangle boundaries) {
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth() ||
                bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Remove bullet from array by setting to null
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from array by setting to null
                bullets[i] = null;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from array by setting to null
                    bullets[i] = null;
                    break; // Break since bullet is destroyed after hit
                }
            }
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * 
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        return (tank.getX() < bullet.getX() + bullet.getWidth() &&
                tank.getX() + tank.getWidth() > bullet.getX() &&
                tank.getY() < bullet.getY() + bullet.getHeight() &&
                tank.getY() + tank.getHeight() > bullet.getY());
    }
}