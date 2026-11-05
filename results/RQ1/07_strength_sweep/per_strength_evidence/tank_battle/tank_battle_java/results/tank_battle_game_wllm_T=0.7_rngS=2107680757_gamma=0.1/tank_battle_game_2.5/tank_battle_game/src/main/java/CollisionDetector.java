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
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(bullets, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(bullets, bullet);
                    break;
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                Rectangle bulletBounds = new Rectangle(bullet.getX(), bullet.getY(), 
                                                      bullet.getSize(), bullet.getSize());
                Rectangle mapBounds = map.getBoundaries();
                
                if (!mapBounds.contains(bulletBounds)) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple axis-aligned bounding box collision detection.
     * 
     * @param entity1 first entity (bullet)
     * @param entity2 second entity (tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        Rectangle bulletBounds = new Rectangle(entity1.getX(), entity1.getY(), 
                                              entity1.getSize(), entity1.getSize());
        Rectangle tankBounds = new Rectangle(entity2.getX(), entity2.getY(), 
                                            30, 30); // Assuming tank size is 30x30
        
        return bulletBounds.intersects(tankBounds);
    }
    
    /**
     * Removes a bullet from the bullets array.
     * 
     * @param bullets array of bullets
     * @param bullet bullet to remove
     */
    private void removeBullet(Bullet[] bullets, Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}