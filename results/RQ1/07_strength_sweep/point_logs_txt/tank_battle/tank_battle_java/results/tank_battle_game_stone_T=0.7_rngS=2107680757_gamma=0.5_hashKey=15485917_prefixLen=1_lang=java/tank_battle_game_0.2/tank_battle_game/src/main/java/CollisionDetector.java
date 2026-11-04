/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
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
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map boundaries
            if (!mapBoundaries.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet from array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet from array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet from array
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simplified collision detection using bounding boxes.
     * 
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simplified collision detection using distance
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate distance between tank and bullet
        double distance = Math.sqrt(Math.pow(tankX - bulletX, 2) + Math.pow(tankY - bulletY, 2));
        
        // Collision occurs if distance is less than a threshold (simplified)
        // In a real game, this would be based on actual tank/bullet sizes
        return distance < 20;
    }
}