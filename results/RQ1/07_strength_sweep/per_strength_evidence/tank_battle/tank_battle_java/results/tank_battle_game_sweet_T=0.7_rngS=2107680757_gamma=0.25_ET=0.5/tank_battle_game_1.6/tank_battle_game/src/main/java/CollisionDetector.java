/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It handles collision detection between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    // List to store detected collisions
    private java.util.List<Collision> collisions;

    /**
     * Constructor for the CollisionDetector class.
     * Initializes the collisions list.
     */
    public CollisionDetector() {
        this.collisions = new java.util.ArrayList<>();
    }

    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Check collisions between player and enemies
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                if (isColliding(player, enemy)) {
                    this.collisions.add(new Collision(player, enemy));
                }
            }
        }
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is out of bounds
                if (!map.isBulletInBounds(bullet)) {
                    this.collisions.add(new Collision(bullet, map));
                    continue;
                }
                
                // Check collision with player
                if (isColliding(bullet, player)) {
                    this.collisions.add(new Collision(bullet, player));
                }
                
                // Check collision with enemies
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            this.collisions.add(new Collision(bullet, enemy));
                        }
                    }
                }
            }
        }
    }

    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a size
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming a fixed size for simplicity (e.g., 20x20)
        int size = 20;
        
        return x1 < x2 + size &&
               x1 + size > x2 &&
               y1 < y2 + size &&
               y1 + size > y2;
    }

    /**
     * Gets the list of detected collisions.
     *
     * @return list of collisions
     */
    public java.util.List<Collision> getCollisions() {
        return this.collisions;
    }
}