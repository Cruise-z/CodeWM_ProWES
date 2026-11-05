/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    // Store detected collisions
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
     * This method checks for collisions between player tanks, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player   the player tank
     * @param enemies  array of enemy tanks
     * @param bullets  array of bullets
     * @param map      the game map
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
        
        // Check collisions between bullets and enemies
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is within map boundaries
                if (!map.isBulletWithinBoundaries(bullet)) {
                    this.collisions.add(new Collision(bullet, map));
                    continue;
                }
                
                // Check collision with each enemy
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            this.collisions.add(new Collision(bullet, enemy));
                        }
                    }
                }
                
                // Check collision with player
                if (isColliding(bullet, player)) {
                    this.collisions.add(new Collision(bullet, player));
                }
            }
        }
        
        // Check collisions between player and map boundaries
        if (!map.isTankWithinBoundaries(player)) {
            this.collisions.add(new Collision(player, map));
        }
        
        // Check collisions between enemies and map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                if (!map.isTankWithinBoundaries(enemy)) {
                    this.collisions.add(new Collision(enemy, map));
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
        // Assuming entities have getX(), getY() methods
        // and some concept of size or radius
        
        // For simplicity, we assume a fixed size for tanks and bullets
        int tankSize = 30;
        int bulletSize = 5;
        
        // Get positions
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate distance between centers
        double dx = x1 - x2;
        double dy = y1 - y2;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if distance is less than sum of radii
        // For tanks: radius = tankSize / 2
        // For bullets: radius = bulletSize / 2
        int radius1 = (entity1 instanceof Tank) ? tankSize / 2 : bulletSize / 2;
        int radius2 = (entity2 instanceof Tank) ? tankSize / 2 : bulletSize / 2;
        
        return distance < (radius1 + radius2);
    }

    /**
     * Gets the list of detected collisions.
     *
     * @return list of collisions
     */
    public java.util.List<Collision> getCollisions() {
        return this.collisions;
    }

    /**
     * Inner class to represent a collision event.
     */
    public static class Collision {
        private Entity entity1;
        private Entity entity2;

        /**
         * Constructor for Collision.
         *
         * @param entity1 first entity involved in collision
         * @param entity2 second entity involved in collision
         */
        public Collision(Entity entity1, Entity entity2) {
            this.entity1 = entity1;
            this.entity2 = entity2;
        }

        /**
         * Gets the first entity in the collision.
         *
         * @return first entity
         */
        public Entity getEntity1() {
            return this.entity1;
        }

        /**
         * Gets the second entity in the collision.
         *
         * @return second entity
         */
        public Entity getEntity2() {
            return this.entity2;
        }
    }

    /**
     * Interface for entities that can be involved in collisions.
     */
    public interface Entity {
        int getX();
        int getY();
    }
}