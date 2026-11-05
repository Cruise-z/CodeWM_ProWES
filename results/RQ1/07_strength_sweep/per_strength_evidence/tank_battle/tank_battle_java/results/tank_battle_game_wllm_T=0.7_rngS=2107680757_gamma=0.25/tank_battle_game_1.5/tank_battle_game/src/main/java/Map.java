/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Get the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle boundary.
     * This is a simple implementation for boundary checking.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor to create a rectangle with given parameters.
         * 
         * @param x x-coordinate of top-left corner
         * @param y y-coordinate of top-left corner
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
         * Check if a point is contained within this rectangle.
         * 
         * @param point an array containing [x, y] coordinates
         * @return true if point is inside the rectangle, false otherwise
         */
        public boolean contains(int[] point) {
            int px = point[0];
            int py = point[1];
            return px >= this.x && px < this.x + this.width && 
                   py >= this.y && py < this.y + this.height;
        }
    }
}