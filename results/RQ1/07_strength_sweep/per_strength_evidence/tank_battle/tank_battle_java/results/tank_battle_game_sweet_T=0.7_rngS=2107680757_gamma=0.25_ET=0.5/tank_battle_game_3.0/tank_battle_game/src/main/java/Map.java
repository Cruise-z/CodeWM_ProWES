/**
 * Map class represents the game map boundaries.
 * It provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private static final int MAP_X_MIN = 0;
    private static final int MAP_Y_MIN = 0;
    private static final int MAP_X_MAX = MAP_WIDTH;
    private static final int MAP_Y_MAX = MAP_HEIGHT;

    /**
     * Gets the boundaries of the map as a rectangle.
     * This method returns the minimum and maximum coordinates of the map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X_MIN, MAP_Y_MIN, MAP_X_MAX, MAP_Y_MAX);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= MAP_X_MIN && x <= MAP_X_MAX && y >= MAP_Y_MIN && y <= MAP_Y_MAX;
    }
    
    /**
     * Checks if a given rectangle is completely within the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle is fully within the map boundaries, false otherwise
     */
    public boolean isRectangleInBounds(Rectangle rect) {
        return rect.getX() >= MAP_X_MIN && 
               rect.getX() + rect.getWidth() <= MAP_X_MAX &&
               rect.getY() >= MAP_Y_MIN && 
               rect.getY() + rect.getHeight() <= MAP_Y_MAX;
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