/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries as a rectangle
    private static final int MAP_X_MIN = 0;
    private static final int MAP_Y_MIN = 0;
    private static final int MAP_X_MAX = MAP_WIDTH;
    private static final int MAP_Y_MAX = MAP_HEIGHT;

    /**
     * Get the boundaries of the map as a rectangle.
     * The rectangle defines the minimum and maximum coordinates of the map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X_MIN, MAP_Y_MIN, MAP_X_MAX, MAP_Y_MAX);
    }
    
    /**
     * Inner class to represent a rectangle with x, y, width, and height.
     * This is used to define the map boundaries.
     */
    public static class Rectangle {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        /**
         * Constructor to initialize a rectangle with given parameters.
         *
         * @param x      x coordinate of the top-left corner
         * @param y      y coordinate of the top-left corner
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
         * Get the x coordinate of the top-left corner.
         *
         * @return x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Get the y coordinate of the top-left corner.
         *
         * @return y coordinate
         */
        public int getY() {
            return y;
        }
        
        /**
         * Get the width of the rectangle.
         *
         * @return width
         */
        public int getWidth() {
            return width;
        }
        
        /**
         * Get the height of the rectangle.
         *
         * @return height
         */
        public int getHeight() {
            return height;
        }
    }
}