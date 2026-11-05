/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core collision rules for tanks and bullets.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates game state accordingly.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null || bullet.isExpired()) {
                continue;
            }
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullet.setExpired(true);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (checkCollision(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullet.setExpired(true);
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game objects (tank or bullet) are colliding.
     * Uses axis-aligned bounding box collision detection.
     *
     * @param obj1 first game object (bullet or tank)
     * @param obj2 second game object (bullet or tank)
     * @return true if objects are colliding, false otherwise
     */
    private boolean checkCollision(GameObject obj1, GameObject obj2) {
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }
}