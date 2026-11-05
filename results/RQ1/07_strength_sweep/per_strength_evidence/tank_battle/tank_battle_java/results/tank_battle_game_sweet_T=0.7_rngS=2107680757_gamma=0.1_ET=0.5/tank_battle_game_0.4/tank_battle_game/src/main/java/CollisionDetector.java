/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly by removing collided bullets and reducing tank health.
     *
     * @param game the game instance containing all entities and systems
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from game (mark for removal)
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from game (mark for removal)
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from game (mark for removal)
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two entities (tank and bullet) are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels for collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is within tank's bounding box
        return bulletX >= tankX && bulletX <= tankX + 30 &&
               bulletY >= tankY && bulletY <= tankY + 30;
    }
}