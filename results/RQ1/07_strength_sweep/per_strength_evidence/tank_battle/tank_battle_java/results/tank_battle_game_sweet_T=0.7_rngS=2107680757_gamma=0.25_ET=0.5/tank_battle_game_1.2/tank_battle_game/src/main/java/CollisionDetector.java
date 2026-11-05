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
     * Checks for collisions between player tank, enemy tanks, bullets, and map boundaries.
     *
     * @param player   the player tank
     * @param enemies  array of enemy tanks
     * @param bullets  array of bullets
     * @param map      the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Check player-tank collisions
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                if (isColliding(player, enemy)) {
                    this.collisions.add(new Collision(player, enemy));
                }
            }
        }
        
        // Check enemy-tank collisions
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && enemies[i].getHealth() > 0) {
                for (int j = i + 1; j < enemies.length; j++) {
                    if (enemies[j] != null && enemies[j].getHealth() > 0) {
                        if (isColliding(enemies[i], enemies[j])) {
                            this.collisions.add(new Collision(enemies[i], enemies[j]));
                        }
                    }
                }
            }
        }
        
        // Check bullet collisions
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is out of bounds
                if (!map.isBulletWithinBounds(bullet)) {
                    this.collisions.add(new Collision(bullet, map));
                    continue;
                }
                
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    this.collisions.add(new Collision(bullet, player));
                    continue;
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            this.collisions.add(new Collision(bullet, enemy));
                            break; // Break after first hit to avoid multiple hits
                        }
                    }
                }
            }
        }
    }

    /**
     * Checks if two entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple rectangular collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a size of 50x50 for collision detection
        int size = 50;
        
        return (x1 < x2 + size && x1 + size > x2 && y1 < y2 + size && y1 + size > y2);
    }

    /**
     * Gets the list of detected collisions.
     *
     * @return list of Collision objects
     */
    public java.util.List<Collision> getCollisions() {
        return new java.util.ArrayList<>(this.collisions);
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