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
        // Get game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks/enemies
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check collision with player tank
                if (isColliding(player, bullet)) {
                    player.setHealth(player.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    continue;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(enemies[j], bullet)) {
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
                        bullets[i] = null; // Remove bullet
                        break;
                    }
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                Rectangle bulletBounds = new Rectangle(bullet.getX(), bullet.getY(), 
                                                     bullet.getWidth(), bullet.getHeight());
                Rectangle mapBounds = map.getBoundaries();
                
                // If bullet goes out of bounds, remove it
                if (!mapBounds.intersects(bulletBounds)) {
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        Rectangle rect1 = new Rectangle(entity1.getX(), entity1.getY(), 
                                       entity1.getWidth(), entity1.getHeight());
        Rectangle rect2 = new Rectangle(entity2.getX(), entity2.getY(), 
                                       entity2.getWidth(), entity2.getHeight());
        return rect1.intersects(rect2);
    }
}