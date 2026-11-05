/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between player and enemies
        for (Tank enemy : enemies) {
            if (player != null && enemy != null && 
                isColliding(player, enemy)) {
                // Handle player-enemy collision
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle bullet-enemy collision
                    enemy.setHealth(enemy.getHealth() - 25);
                    // Remove the bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    System.arraycopy(bullets, 0, newBullets, 0, i);
                    System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                    game.getBullets()[i] = null; // Mark for removal
                    break;
                }
            }
        }
        
        // Check collisions between bullets and player
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (player != null && isColliding(bullet, player)) {
                // Handle bullet-player collision
                player.setHealth(player.getHealth() - 15);
                // Remove the bullet
                Bullet[] newBullets = new Bullet[bullets.length - 1];
                System.arraycopy(bullets, 0, newBullets, 0, i);
                System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                game.getBullets()[i] = null; // Mark for removal
                break;
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                // Remove out-of-bounds bullet
                Bullet[] newBullets = new Bullet[bullets.length - 1];
                System.arraycopy(bullets, 0, newBullets, 0, i);
                System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                game.getBullets()[i] = null; // Mark for removal
                break;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities are 20x20 pixels for simplicity
        int size = 20;
        
        return (x1 < x2 + size && x1 + size > x2 && 
                y1 < y2 + size && y1 + size > y2);
    }
}