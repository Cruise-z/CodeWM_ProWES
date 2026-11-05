/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between tanks, bullets, and map boundaries.
     * This method checks for collisions between player/enemy tanks and bullets,
     * and updates the game state accordingly.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets currently in play
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player tank and enemy tanks
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle player-enemy collision
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
        
        // Check collisions between enemy tanks and bullets
        for (Tank enemy : enemies) {
            for (Bullet bullet : bullets) {
                if (isColliding(enemy, bullet)) {
                    // Handle enemy-bullet collision
                    enemy.setHealth(enemy.getHealth() - 20);
                    // Remove the bullet from the game
                    removeBullet(bullets, bullet);
                }
            }
        }
        
        // Check collisions between player tank and bullets
        for (Bullet bullet : bullets) {
            if (isColliding(player, bullet)) {
                // Handle player-bullet collision
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet from the game
                removeBullet(bullets, bullet);
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    // Remove the bullet from the game
                    removeBullet(bullets, bullet);
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simplified collision detection method using axis-aligned bounding box (AABB).
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getHeight() + entity1.getY() > entity2.getY();
    }
    
    /**
     * Removes a bullet from the bullets array.
     * This method replaces the bullet reference with null to mark it for removal.
     *
     * @param bullets array of bullets
     * @param bullet the bullet to remove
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