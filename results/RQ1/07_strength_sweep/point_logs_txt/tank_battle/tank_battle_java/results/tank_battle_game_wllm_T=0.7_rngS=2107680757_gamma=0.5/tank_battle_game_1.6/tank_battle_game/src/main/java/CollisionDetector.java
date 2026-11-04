/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the game state based on detected collisions.
     * 
     * @param game The current game instance containing all game entities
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
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after collision
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check if bullets are out of bounds and remove them
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null;
            }
        }
        
        // Clean up null references in bullets array
        Bullet[] cleanedBullets = new Bullet[0];
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Bullet[] temp = new Bullet[cleanedBullets.length + 1];
                System.arraycopy(cleanedBullets, 0, temp, 0, cleanedBullets.length);
                temp[cleanedBullets.length] = bullet;
                cleanedBullets = temp;
            }
        }
        // Note: In a real implementation, we'd need a way to update the game's bullet array
        // For now, we'll assume the game handles this properly through its own logic
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple rectangular collision detection
        // Assuming tank size is 30x30 pixels and bullet size is 5x5 pixels
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Check if bullet is within tank bounds
        return bulletX >= tankX && bulletX <= tankX + 30 &&
               bulletY >= tankY && bulletY <= tankY + 30;
    }
    
    /**
     * Overloaded method to check collision between two tanks.
     * This is a simple bounding box collision detection.
     * 
     * @param tank1 First tank
     * @param tank2 Second tank
     * @return true if tanks are colliding, false otherwise
     */
    private boolean isColliding(Tank tank1, Tank tank2) {
        // Simple rectangular collision detection
        // Assuming tank size is 30x30 pixels
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();
        int tank2X = tank2.getX();
        int tank2Y = tank2.getY();
        
        // Check if tanks overlap
        return tank1X < tank2X + 30 && tank1X + 30 > tank2X &&
               tank1Y < tank2Y + 30 && tank1Y + 30 > tank2Y;
    }
}