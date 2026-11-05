/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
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
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (player != null && isColliding(bulletX, bulletY, player.getX(), player.getY())) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet
                removeBullet(game, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bulletX, bulletY, enemy.getX(), enemy.getY())) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet
                    removeBullet(game, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(enemies, map);
        if (player != null) {
            checkTankBoundaryCollisions(new Tank[]{player}, map);
        }
    }
    
    /**
     * Checks if two points are colliding.
     * This is a simple point-to-point collision detection.
     *
     * @param x1 x coordinate of first point
     * @param y1 y coordinate of first point
     * @param x2 x coordinate of second point
     * @param y2 y coordinate of second point
     * @return true if points are colliding, false otherwise
     */
    private boolean isColliding(int x1, int y1, int x2, int y2) {
        // Simple collision detection: if points are at the same location
        return x1 == x2 && y1 == y2;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy bullets before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy bullets after the index
        System.arraycopy(bullets, index + 1, newBullets, index, bullets.length - index - 1);
        
        // Update the game's bullet array
        game.getBullets()[index] = null; // Clear reference
    }
    
    /**
     * Checks collisions between tanks and map boundaries.
     * This method ensures tanks don't move outside the map.
     *
     * @param tanks array of tanks to check
     * @param map the game map
     */
    private void checkTankBoundaryCollisions(Tank[] tanks, Map map) {
        Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank != null) {
                int tankX = tank.getX();
                int tankY = tank.getY();
                
                // Ensure tank stays within boundaries
                if (tankX < boundaries.x) {
                    tank.setX(boundaries.x);
                } else if (tankX > boundaries.x + boundaries.width) {
                    tank.setX(boundaries.x + boundaries.width);
                }
                
                if (tankY < boundaries.y) {
                    tank.setY(boundaries.y);
                } else if (tankY > boundaries.y + boundaries.height) {
                    tank.setY(boundaries.y + boundaries.height);
                }
            }
        }
    }
}