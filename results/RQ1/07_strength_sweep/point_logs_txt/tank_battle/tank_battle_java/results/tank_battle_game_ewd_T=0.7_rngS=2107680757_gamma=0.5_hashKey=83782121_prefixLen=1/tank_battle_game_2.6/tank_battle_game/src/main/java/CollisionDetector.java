/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, enemies, and the player tank.
     * 
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.takeDamage(25); // Assume each hit deals 25 damage
                    bullets[i] = null; // Remove the bullet
                    break;
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle player hit
                player.takeDamage(10); // Assume each hit deals 10 damage
                bullets[i] = null; // Remove the bullet
            }
        }
        
        // Check collisions between player tank and enemy tanks
        if (player != null) {
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(player, enemy)) {
                    // Handle tank-to-tank collision
                    player.takeDamage(5); // Assume collision deals 5 damage to player
                    enemy.takeDamage(5); // Assume collision deals 5 damage to enemy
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
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a width and height of 30 for collision detection
        int width = 30;
        int height = 30;
        
        return (x1 < x2 + width && x1 + width > x2 && 
                y1 < y2 + height && y1 + height > y2);
    }
}