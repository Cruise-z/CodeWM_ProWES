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
     */
    public CollisionDetector() {
        this.collisions = new java.util.ArrayList<>();
    }

    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    this.collisions.add(new Collision(CollisionType.BULLET_TANK, bullet, player));
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        this.collisions.add(new Collision(CollisionType.BULLET_TANK, bullet, enemy));
                    }
                }
            }
            
            // Check collision with map boundaries
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                this.collisions.add(new Collision(CollisionType.BULLET_MAP_BOUNDARY, bullet, null));
            }
        }
    }

    /**
     * Checks if two rectangular objects are colliding.
     * This is a simple axis-aligned bounding box collision detection.
     *
     * @param obj1 first object (bullet)
     * @param obj2 second object (tank)
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(Bullet obj1, Tank obj2) {
        // Get bullet position and radius
        int bulletX = obj1.getX();
        int bulletY = obj1.getY();
        int bulletRadius = obj1.getRadius();
        
        // Get tank position and dimensions
        int tankX = obj2.getX();
        int tankY = obj2.getY();
        int tankWidth = obj2.getWidth();
        int tankHeight = obj2.getHeight();
        
        // Calculate the closest point on the tank to the bullet
        int closestX = Math.max(tankX, Math.min(bulletX, tankX + tankWidth));
        int closestY = Math.max(tankY, Math.min(bulletY, tankY + tankHeight));
        
        // Calculate distance between bullet center and closest point
        int distanceX = bulletX - closestX;
        int distanceY = bulletY - closestY;
        double distance = Math.sqrt((distanceX * distanceX) + (distanceY * distanceY));
        
        // Check if distance is less than bullet radius (collision occurred)
        return distance < bulletRadius;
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
     * Enum representing different types of collisions.
     */
    public enum CollisionType {
        BULLET_TANK,
        BULLET_MAP_BOUNDARY
    }

    /**
     * Inner class representing a collision event.
     */
    public static class Collision {
        private CollisionType type;
        private Bullet bullet;
        private Tank tank;

        /**
         * Constructor for Collision.
         *
         * @param type type of collision
         * @param bullet bullet involved in collision
         * @param tank tank involved in collision (can be null for map boundary)
         */
        public Collision(CollisionType type, Bullet bullet, Tank tank) {
            this.type = type;
            this.bullet = bullet;
            this.tank = tank;
        }

        /**
         * Gets the type of collision.
         *
         * @return collision type
         */
        public CollisionType getType() {
            return this.type;
        }

        /**
         * Gets the bullet involved in collision.
         *
         * @return bullet
         */
        public Bullet getBullet() {
            return this.bullet;
        }

        /**
         * Gets the tank involved in collision.
         *
         * @return tank (may be null)
         */
        public Tank getTank() {
            return this.tank;
        }
    }
}