/**
 * CollisionDetector class handles collision detection between game entities.
 * It provides methods to detect collisions between bullets and tanks,
 * as well as collisions between tanks and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.getHealth() > 0 && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
    }
    
    /**
     * Detects boundary collisions between tanks and the map.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map containing boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        int mapWidth = boundaries.getWidth();
        int mapHeight = boundaries.getHeight();
        
        for (Tank tank : tanks) {
            if (tank == null) {
                continue;
            }
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check left boundary
            if (tankX < boundaries.getX()) {
                tank.setHealth(0); // Tank dies if it goes out of bounds
            }
            
            // Check right boundary
            if (tankX > mapWidth) {
                tank.setHealth(0); // Tank dies if it goes out of bounds
            }
            
            // Check top boundary
            if (tankY < boundaries.getY()) {
                tank.setHealth(0); // Tank dies if it goes out of bounds
            }
            
            // Check bottom boundary
            if (tankY > mapHeight) {
                tank.setHealth(0); // Tank dies if it goes out of bounds
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simplified collision detection - check if bullet position is within tank bounds
        // Assuming tank size is 20x20 pixels for simplicity
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return (bulletX >= tankX && bulletX <= tankX + 20 &&
                bulletY >= tankY && bulletY <= tankY + 20);
    }
}