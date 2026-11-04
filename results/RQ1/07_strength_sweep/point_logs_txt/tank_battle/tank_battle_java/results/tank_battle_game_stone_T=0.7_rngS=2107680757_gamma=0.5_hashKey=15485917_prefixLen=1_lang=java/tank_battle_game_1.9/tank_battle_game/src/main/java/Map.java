/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions
 * and helps in boundary checking for game entities.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Get the boundaries of the map as a rectangle.
     * This method returns the dimensions of the game map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class representing a rectangle with position and dimensions.
     * This is used to define map boundaries and entity positions.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor to initialize a rectangle with given parameters.
         *
         * @param x      x coordinate of top-left corner
         * @param y      y coordinate of top-left corner
         * @param width  width of the rectangle
         * @param height height of the rectangle
         */
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        /**
         * Get the x coordinate of the rectangle.
         *
         * @return x coordinate
         */
        public int getX() {
            return this.x;
        }
        
        /**
         * Get the y coordinate of the rectangle.
         *
         * @return y coordinate
         */
        public int getY() {
            return this.y;
        }
        
        /**
         * Get the width of the rectangle.
         *
         * @return width
         */
        public int getWidth() {
            return this.width;
        }
        
        /**
         * Get the height of the rectangle.
         *
         * @return height
         */
        public int getHeight() {
            return this.height;
        }
    }
}