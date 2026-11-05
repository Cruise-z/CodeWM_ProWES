/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements collision checks between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks, and updates game state accordingly.
     * 
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet after collision
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet after collision
                    break;
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            Rectangle boundaries = map.getBoundaries();
            if (bullet.getX() < boundaries.x || 
                bullet.getX() > boundaries.x + boundaries.width ||
                bullet.getY() < boundaries.y || 
                bullet.getY() > boundaries.y + boundaries.height) {
                bullets[i] = null; // Remove bullet if it goes out of bounds
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision check.
     * 
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a fixed size for collision detection
        // For simplicity, we'll use a fixed size of 20x20 pixels
        int size1 = 20;
        int size2 = 20;
        
        return (x1 < x2 + size2 && 
                x1 + size1 > x2 && 
                y1 < y2 + size2 && 
                y1 + size1 > y2);
    }
}