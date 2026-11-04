/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when tanks, bullets, and map boundaries interact.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check if bullet is out of map boundaries
                if (!mapBoundaries.contains(bullet.getX(), bullet.getY()) ||
                    !mapBoundaries.contains(bullet.getX() + bullet.getWidth(), bullet.getY() + bullet.getHeight())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, mapBoundaries);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, mapBoundaries);
            }
        }
        
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(bullets, player, enemies);
    }
    
    /**
     * Checks if a tank collides with map boundaries and adjusts its position if needed.
     * 
     * @param tank the tank to check
     * @param boundaries the map boundaries
     */
    private void checkTankBoundaryCollisions(Tank tank, Rectangle boundaries) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < boundaries.x) {
            tank.setX(boundaries.x);
        } else if (tankX + tankWidth > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width - tankWidth);
        }
        
        if (tankY < boundaries.y) {
            tank.setY(boundaries.y);
        } else if (tankY + tankHeight > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height - tankHeight);
        }
    }
    
    /**
     * Checks collisions between bullets and tanks.
     * 
     * @param bullets array of bullets in the game
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check each bullet against player and enemies
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                int bulletWidth = bullet.getWidth();
                int bulletHeight = bullet.getHeight();
                
                // Check collision with player tank
                if (isColliding(player, bullet)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(enemies[j], bullet)) {
                        // Reduce enemy health
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
                        // Remove bullet
                        bullets[i] = null;
                        break; // Break since bullet is destroyed
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int width1 = entity1.getWidth();
        int height1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int width2 = entity2.getWidth();
        int height2 = entity2.getHeight();
        
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
}