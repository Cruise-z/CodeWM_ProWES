/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor initializes the map with default boundaries.
     * The map has a width of 800 and height of 600 pixels.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return a rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Checks if a given bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if the bullet is within the map boundaries, false otherwise
     */
    public boolean isBulletWithinBounds(Bullet bullet) {
        return isWithinBounds(bullet.getX(), bullet.getY());
    }
    
    /**
     * Rectangle class to represent map boundaries.
     * This is a simple implementation of a rectangle with x, y, width, and height.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor to initialize a rectangle with given parameters.
         * 
         * @param x the x-coordinate of the top-left corner
         * @param y the y-coordinate of the top-left corner
         * @param width the width of the rectangle
         * @param height the height of the rectangle
         */
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        /**
         * Gets the x-coordinate of the top-left corner.
         * 
         * @return the x-coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y-coordinate of the top-left corner.
         * 
         * @return the y-coordinate
         */
        public int getY() {
            return y;
        }
        
        /**
         * Gets the width of the rectangle.
         * 
         * @return the width
         */
        public int getWidth() {
            return width;
        }
        
        /**
         * Gets the height of the rectangle.
         * 
         * @return the height
         */
        public int getHeight() {
            return height;
        }
    }
}