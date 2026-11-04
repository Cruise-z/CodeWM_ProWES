/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities in the provided game state.
     * 
     * @param game the current game state containing entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between player and enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                if (isColliding(player, enemy)) {
                    // Handle player-enemy collision
                    player.setHealth(player.getHealth() - 1);
                    enemy.setHealth(enemy.getHealth() - 1);
                }
            }
        }
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player
                if (player != null && isColliding(player, bullet)) {
                    player.setHealth(player.getHealth() - 1);
                    bullets[i] = null; // Remove bullet
                }
                
                // Check collision with enemies
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(enemy, bullet)) {
                        enemy.setHealth(enemy.getHealth() - 1);
                        bullets[i] = null; // Remove bullet
                        break; // Break since bullet is destroyed
                    }
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                    bullets[i] = null; // Remove bullet
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Tank entity2) {
        // Simple rectangle collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int width1 = 40; // Tank width
        int height1 = 40; // Tank height
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int width2 = 40; // Tank width
        int height2 = 40; // Tank height
        
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * 
     * @param tank the tank to check
     * @param bullet the bullet to check
     * @return true if tank and bullet are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple rectangle collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Tank width
        int tankHeight = 40; // Tank height
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletSize = 5; // Bullet size
        
        return bulletX < tankX + tankWidth &&
               bulletX + bulletSize > tankX &&
               bulletY < tankY + tankHeight &&
               bulletY + bulletSize > tankY;
    }
}