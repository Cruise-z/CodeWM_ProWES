/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return A rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class representing a rectangle with x, y, width, and height.
     */
    public static class Rectangle {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        /**
         * Constructor initializes a rectangle with the specified parameters.
         * 
         * @param x The x coordinate of the top-left corner
         * @param y The y coordinate of the top-left corner
         * @param width The width of the rectangle
         * @param height The height of the rectangle
         */
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        /**
         * Gets the x coordinate of the top-left corner.
         * 
         * @return The x coordinate
         */
        public int getX() {
            return this.x;
        }
        
        /**
         * Gets the y coordinate of the top-left corner.
         * 
         * @return The y coordinate
         */
        public int getY() {
            return this.y;
        }
        
        /**
         * Gets the width of the rectangle.
         * 
         * @return The width
         */
        public int getWidth() {
            return this.width;
        }
        
        /**
         * Gets the height of the rectangle.
         * 
         * @return The height
         */
        public int getHeight() {
            return this.height;
        }
    }
}