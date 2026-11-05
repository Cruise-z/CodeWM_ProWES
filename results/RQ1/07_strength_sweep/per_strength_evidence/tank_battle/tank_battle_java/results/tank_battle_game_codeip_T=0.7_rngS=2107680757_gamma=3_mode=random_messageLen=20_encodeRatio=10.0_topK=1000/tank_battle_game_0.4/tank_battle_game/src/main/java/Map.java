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
     * Constructor initializes the map boundaries.
     * Sets default boundaries for a standard game map.
     */
    public Map() {
        // Set default map boundaries
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;  // Default width
        this.maxY = 600;  // Default height
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Inner class representing a rectangle with position and dimensions.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor initializes a rectangle with position and dimensions.
         * 
         * @param x x coordinate of top-left corner
         * @param y y coordinate of top-left corner
         * @param width width of the rectangle
         * @param height height of the rectangle
         */
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        /**
         * Checks if a point is contained within this rectangle.
         * 
         * @param pointX x coordinate of the point
         * @param pointY y coordinate of the point
         * @return true if point is contained, false otherwise
         */
        public boolean contains(int pointX, int pointY) {
            return pointX >= x && pointX <= x + width && 
                   pointY >= y && pointY <= y + height;
        }
        
        // Getters for rectangle properties
        public int getX() {
            return x;
        }
        
        public int getY() {
            return y;
        }
        
        public int getWidth() {
            return width;
        }
        
        public int getHeight() {
            return height;
        }
    }
}