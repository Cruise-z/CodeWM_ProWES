/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * Returns a rectangle representing the map boundaries.
     *
     * @return Rectangle representing map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Rectangle class to represent boundaries.
     * This is a simple implementation for boundary checking.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor for Rectangle class.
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
         * @return true if the point is inside the rectangle, false otherwise
         */
        public boolean contains(int pointX, int pointY) {
            return pointX >= x && pointX < x + width && 
                   pointY >= y && pointY < y + height;
        }
        
        /**
         * Gets the x coordinate of the rectangle.
         *
         * @return x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y coordinate of the rectangle.
         *
         * @return y coordinate
         */
        public int getY() {
            return y;
        }
        
        /**
         * Gets the width of the rectangle.
         *
         * @return width
         */
        public int getWidth() {
            return width;
        }
        
        /**
         * Gets the height of the rectangle.
         *
         * @return height
         */
        public int getHeight() {
            return height;
        }
    }
}