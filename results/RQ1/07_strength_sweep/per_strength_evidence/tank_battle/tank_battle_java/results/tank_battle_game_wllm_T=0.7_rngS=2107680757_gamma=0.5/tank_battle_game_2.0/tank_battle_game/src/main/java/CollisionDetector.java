/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player and enemies
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle player-enemy collision
                player.takeDamage(10);
                enemy.takeDamage(10);
            }
        }
        
        // Check collisions between bullets and enemies
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Handle bullet-enemy collision
                        bullet.hit();
                        enemy.takeDamage(25);
                    }
                }
                
                // Check if bullet hits map boundaries
                if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                    bullet.hit();
                }
            }
        }
        
        // Check collisions between bullets and player
        for (Bullet bullet : bullets) {
            if (bullet != null && isColliding(bullet, player)) {
                // Handle bullet-player collision
                bullet.hit();
                player.takeDamage(20);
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
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}