/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    // Store detected collisions
    private java.util.List<String> collisions;

    /**
     * Constructor for the CollisionDetector class.
     * Initializes the collisions list.
     */
    public CollisionDetector() {
        this.collisions = new java.util.ArrayList<>();
    }

    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player bullet with enemies
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check if bullet is within map bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                this.collisions.add("bullet_out_of_bounds");
                continue;
            }
            
            // Check collision with each enemy
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected
                if (distance < 20) { // Assuming tank radius is 20
                    this.collisions.add("player_bullet_hit_enemy");
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    break; // One hit per bullet
                }
            }
        }
        
        // Check collisions for enemy bullets with player
        for (Tank enemy : enemies) {
            if (enemy == null || enemy.getHealth() <= 0) continue;
            
            // Simulate enemy firing (for simplicity, assume one bullet per enemy)
            // In a real implementation, this would be more complex
            // For now, we'll just check if an enemy is close enough to the player
            int dx = enemy.getX() - player.getX();
            int dy = enemy.getY() - player.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);
            
            // If enemy is close to player, simulate a bullet
            if (distance < 100) { // Arbitrary range
                this.collisions.add("enemy_bullet_hit_player");
                player.setHealth(player.getHealth() - 5); // Reduce player health
            }
        }
        
        // Check if player is out of bounds
        if (!mapBounds.contains(player.getX(), player.getY())) {
            this.collisions.add("player_out_of_bounds");
        }
    }

    /**
     * Gets the list of detected collisions.
     * 
     * @return list of collision strings
     */
    public java.util.List<String> getCollisions() {
        return this.collisions;
    }
}