/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries as a rectangle
    private static final int MAP_X = 0;
    private static final int MAP_Y = 0;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X, MAP_Y, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle.
     * This is a simple implementation for boundary checking.
     */
    public static class Rectangle {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        /**
         * Constructor for Rectangle.
         * 
         * @param x x-coordinate of the top-left corner
         * @param y y-coordinate of the top-left corner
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
         * @param pointX x-coordinate of the point
         * @param pointY y-coordinate of the point
         * @return true if the point is inside the rectangle, false otherwise
         */
        public boolean contains(int pointX, int pointY) {
            return pointX >= x && pointX <= x + width && 
                   pointY >= y && pointY <= y + height;
        }
    }
}