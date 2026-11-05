/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities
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
            if (player != null && !player.isDestroyed()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25);
                    // Remove the bullet after collision
                    removeBullet(game, bullet);
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && !enemy.isDestroyed()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25);
                        // Remove the bullet after collision
                        removeBullet(game, bullet);
                        break;
                    }
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && isOutOfBounds(bullet, map)) {
                // Remove the bullet
                removeBulletAt(game, i);
            }
        }
    }
    
    /**
     * Checks if two rectangles are colliding.
     * 
     * @param rect1 First rectangle
     * @param rect2 Second rectangle
     * @return true if rectangles are colliding, false otherwise
     */
    private boolean isColliding(java.awt.Rectangle rect1, java.awt.Rectangle rect2) {
        return rect1.intersects(rect2);
    }
    
    /**
     * Checks if a bullet is colliding with a tank.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        java.awt.Rectangle bulletRect = new java.awt.Rectangle(
            bullet.getX(), 
            bullet.getY(), 
            bullet.getWidth(), 
            bullet.getHeight()
        );
        
        java.awt.Rectangle tankRect = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            tank.getWidth(), 
            tank.getHeight()
        );
        
        return isColliding(bulletRect, tankRect);
    }
    
    /**
     * Checks if a bullet is out of map boundaries.
     * 
     * @param bullet The bullet to check
     * @param map The map to check against
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        return !boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Removes a specific bullet from the game.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        Bullet[] currentBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int index = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[index++] = b;
            }
        }
        
        game.setBullets(newBullets);
    }
    
    /**
     * Removes a bullet at a specific index from the game.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBulletAt(Game game, int index) {
        Bullet[] currentBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int newIndex = 0;
        
        for (int i = 0; i < currentBullets.length; i++) {
            if (i != index) {
                newBullets[newIndex++] = currentBullets[i];
            }
        }
        
        game.setBullets(newBullets);
    }
}