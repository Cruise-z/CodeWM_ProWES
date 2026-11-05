/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the health of tanks and removes collided bullets.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Simple bounding box collision detection
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 25);
                    
                    // Remove the bullet
                    bullets[i] = null;
                    break;
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 25);
                    
                    // Remove the bullet
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param bullet the bullet entity
     * @param tank the tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using bounding boxes
        // Assuming both entities have a size of 20x20 for collision detection
        final int COLLISION_SIZE = 20;
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if the bullet and tank rectangles overlap
        return (bulletX < tankX + COLLISION_SIZE &&
                bulletX + COLLISION_SIZE > tankX &&
                bulletY < tankY + COLLISION_SIZE &&
                bulletY + COLLISION_SIZE > tankY);
    }
}