/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (enemies and player)
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check collision with player tank
                if (player != null && isColliding(bulletX, bulletY, player.getX(), player.getY())) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove bullet
                    bullets[i] = null;
                    
                    // Check if player is destroyed
                    if (player.getHealth() <= 0) {
                        // Game over logic can be added here
                        game.setRunning(false);
                    }
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bulletX, bulletY, enemies[j].getX(), enemies[j].getY())) {
                        // Reduce enemy health
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
                        
                        // Remove bullet
                        bullets[i] = null;
                        
                        // Check if enemy is destroyed
                        if (enemies[j].getHealth() <= 0) {
                            // Remove enemy tank
                            enemies[j] = null;
                        }
                        
                        // Break inner loop since bullet is destroyed
                        break;
                    }
                }
                
                // Check if bullet is out of bounds
                if (!map.isInBounds(bulletX, bulletY)) {
                    // Remove bullet
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if two points are colliding.
     * This is a simple distance-based collision detection.
     *
     * @param x1 x coordinate of first point
     * @param y1 y coordinate of first point
     * @param x2 x coordinate of second point
     * @param y2 y coordinate of second point
     * @return true if the points are colliding, false otherwise
     */
    private boolean isColliding(int x1, int y1, int x2, int y2) {
        // Simple distance check - if distance is less than threshold, consider it a collision
        // Using squared distance to avoid expensive sqrt calculation
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming collision threshold of 20 pixels
        return distanceSquared < 400; // 20*20 = 400
    }
}