/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets Array of active bullets in the game
     * @param enemies Array of enemy tanks
     * @param player Player tank
     * @param map Game map boundaries
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player
                // For simplicity, we'll just remove the bullet
                bullets[i] = null;
                // Reduce player health (implementation details omitted for brevity)
                // player.takeDamage();
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    // For simplicity, we'll just remove the bullet and enemy
                    bullets[i] = null;
                    enemies[j] = null;
                    // Increase score (implementation details omitted for brevity)
                    // scoreBoard.increaseScore();
                    break;
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 && 
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 30 > entity2.getY();
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check
     * @param map The game map
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside boundaries
        if (tankX < boundaries.x) {
            tankX = boundaries.x;
        } else if (tankX > boundaries.width - 30) {
            tankX = boundaries.width - 30;
        }
        
        if (tankY < boundaries.y) {
            tankY = boundaries.y;
        } else if (tankY > boundaries.height - 30) {
            tankY = boundaries.height - 30;
        }
        
        // Update tank position if needed (implementation details omitted for brevity)
        // tank.setX(tankX);
        // tank.setY(tankY);
    }
}