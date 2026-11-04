/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks, as well as 
     * bullets and map boundaries.
     * 
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Handle player hit
                player.takeDamage(10);
                // Remove bullet
                removeBullet(bullet, bullets);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    // Handle enemy hit
                    enemy.takeDamage(10);
                    // Remove bullet
                    removeBullet(bullet, bullets);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet
                removeBullet(bullet, bullets);
            }
        }
    }
    
    /**
     * Checks if two rectangles are colliding.
     * 
     * @param rect1 first rectangle
     * @param rect2 second rectangle
     * @return true if rectangles are colliding, false otherwise
     */
    private boolean isColliding(Rectangle rect1, Rectangle rect2) {
        return rect1.getX() < rect2.getX() + rect2.getWidth() &&
               rect1.getX() + rect1.getWidth() > rect2.getX() &&
               rect1.getY() < rect2.getY() + rect2.getHeight() &&
               rect1.getY() + rect1.getHeight() > rect2.getY();
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * 
     * @param tank the tank to check
     * @param bullet the bullet to check
     * @return true if tank and bullet are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        Rectangle tankRect = new Rectangle(
            tank.getX(), 
            tank.getY(), 
            tank.getWidth(), 
            tank.getHeight()
        );
        Rectangle bulletRect = new Rectangle(
            bullet.getX(), 
            bullet.getY(), 
            bullet.getWidth(), 
            bullet.getHeight()
        );
        return isColliding(tankRect, bulletRect);
    }
    
    /**
     * Removes a bullet from the array of bullets.
     * 
     * @param bullet the bullet to remove
     * @param bullets the array of bullets
     */
    private void removeBullet(Bullet bullet, Bullet[] bullets) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}