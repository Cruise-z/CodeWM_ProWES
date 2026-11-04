/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;

    /**
     * Default constructor initializes map boundaries.
     * Sets default boundaries for the game map.
     */
    public Map() {
        // Set default map boundaries
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }

    /**
     * Get the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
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
         * Constructor for Rectangle.
         * 
         * @param x x coordinate of top-left corner
         * @param y y coordinate of top-left corner
         * @param width width of rectangle
         * @param height height of rectangle
         */
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        /**
         * Check if a point is contained within this rectangle.
         * 
         * @param pointX x coordinate of point to check
         * @param pointY y coordinate of point to check
         * @return true if point is inside rectangle, false otherwise
         */
        public boolean contains(int pointX, int pointY) {
            return pointX >= x && pointX <= x + width && 
                   pointY >= y && pointY <= y + height;
        }
    }
}