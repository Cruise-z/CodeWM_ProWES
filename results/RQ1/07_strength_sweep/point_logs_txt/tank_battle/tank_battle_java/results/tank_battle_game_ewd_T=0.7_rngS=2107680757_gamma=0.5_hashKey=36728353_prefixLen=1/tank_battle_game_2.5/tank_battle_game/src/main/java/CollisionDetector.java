/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates tank health when hit and removes bullets that collide.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet from the array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet from the array
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Remove null bullets from the array
        Bullet[] newBullets = new Bullet[0];
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Bullet[] temp = new Bullet[newBullets.length + 1];
                System.arraycopy(newBullets, 0, temp, 0, newBullets.length);
                temp[newBullets.length] = bullet;
                newBullets = temp;
            }
        }
        game.setBullets(newBullets);
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * Simple distance-based collision detection.
     *
     * @param tank the tank to check
     * @param bullet the bullet to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: if bullet position is close to tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define a simple collision radius
        int collisionRadius = 15;
        
        // Calculate distance between tank and bullet
        int deltaX = tankX - bulletX;
        int deltaY = tankY - bulletY;
        int distanceSquared = deltaX * deltaX + deltaY * deltaY;
        
        // Compare with collision radius squared
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}