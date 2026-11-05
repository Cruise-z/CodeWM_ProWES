/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as boundary collisions for bullets.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game components
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check bullet boundary collision
                if (!isInBounds(bullet, mapBounds)) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null && isColliding(bullet, player)) {
                    player.setHealth(player.getHealth() - 10);
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullet, enemies[j])) {
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet The bullet to check
     * @param boundaries The map boundaries
     * @return true if bullet is within boundaries, false otherwise
     */
    private boolean isInBounds(Bullet bullet, Rectangle boundaries) {
        return bullet.getX() >= boundaries.x && 
               bullet.getX() <= boundaries.x + boundaries.width &&
               bullet.getY() >= boundaries.y && 
               bullet.getY() <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First entity
     * @param entity2 Second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}