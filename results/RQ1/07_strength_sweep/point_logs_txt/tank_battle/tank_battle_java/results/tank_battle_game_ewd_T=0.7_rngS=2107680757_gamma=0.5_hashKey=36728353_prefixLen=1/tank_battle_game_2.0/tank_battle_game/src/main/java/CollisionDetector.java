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
        // Get references to game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check if bullet is out of map boundaries
                if (!mapBoundaries.contains(bulletX, bulletY)) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null && isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove the bullet
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullet, enemies[j])) {
                        // Reduce enemy health
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
                        // Remove the bullet
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision check
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assume both entities have a size of 20x20 for collision detection
        int size = 20;
        
        return (x1 < x2 + size && x1 + size > x2 && 
                y1 < y2 + size && y1 + size > y2);
    }
}