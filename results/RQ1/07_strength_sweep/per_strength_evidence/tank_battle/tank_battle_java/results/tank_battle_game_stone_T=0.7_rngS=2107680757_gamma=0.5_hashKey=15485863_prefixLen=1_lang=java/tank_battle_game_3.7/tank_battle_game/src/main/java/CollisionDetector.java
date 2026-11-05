/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and removes collided bullets from the game.
     *
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        int[] mapBoundaries = map.getBoundaries();
        int mapWidth = mapBoundaries[0];
        int mapHeight = mapBoundaries[1];
        
        // Create a list to store valid bullets (not collided)
        java.util.List<Bullet> validBullets = new java.util.ArrayList<>();
        
        // Check each bullet for collisions
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            boolean bulletDestroyed = false;
            
            // Check collision with map boundaries
            if (bullet.getX() < 0 || bullet.getY() < 0 || 
                bullet.getX() > mapWidth || bullet.getY() > mapHeight) {
                bulletDestroyed = true;
            }
            
            // Check collision with player tank
            if (!bulletDestroyed && player != null) {
                if (isColliding(bullet, player)) {
                    bulletDestroyed = true;
                    // Reduce player health (simplified)
                    player.setHealth(player.getHealth() - 10);
                }
            }
            
            // Check collision with enemy tanks
            if (!bulletDestroyed && enemies != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        bulletDestroyed = true;
                        // Reduce enemy health (simplified)
                        enemy.setHealth(enemy.getHealth() - 10);
                        break;
                    }
                }
            }
            
            // If bullet is not destroyed, add it to valid bullets list
            if (!bulletDestroyed) {
                validBullets.add(bullet);
            }
        }
        
        // Update bullets array with valid bullets
        game.setBullets(validBullets.toArray(new Bullet[0]));
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * Uses a simple distance-based collision detection.
     *
     * @param bullet the Bullet to check
     * @param tank the Tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple circle-based collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Distance between bullet and tank centers
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank has a radius of 20 for collision detection
        // Assume bullet has a radius of 5 for collision detection
        int collisionRadius = 25; // Sum of tank and bullet radii
        
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}