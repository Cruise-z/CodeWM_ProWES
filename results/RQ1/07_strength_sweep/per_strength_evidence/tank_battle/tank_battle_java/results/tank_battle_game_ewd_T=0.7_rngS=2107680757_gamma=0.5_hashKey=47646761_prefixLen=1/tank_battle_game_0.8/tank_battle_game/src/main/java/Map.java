/**
 * Map class represents the game map boundaries.
 * It defines the playable area and provides methods to check boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle with x, y, width and height.
     */
    public static class Rectangle {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        /**
         * Constructor to create a rectangle with specified parameters.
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
         * Gets the x-coordinate of the top-left corner.
         * 
         * @return x-coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y-coordinate of the top-left corner.
         * 
         * @return y-coordinate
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