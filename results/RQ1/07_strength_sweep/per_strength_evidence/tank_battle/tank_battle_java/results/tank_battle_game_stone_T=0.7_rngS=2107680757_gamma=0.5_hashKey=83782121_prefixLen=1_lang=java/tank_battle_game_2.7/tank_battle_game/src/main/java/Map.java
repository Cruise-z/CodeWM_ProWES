/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Represents a rectangle with x, y, width, and height.
     */
    public static class Rectangle {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        /**
         * Constructor for Rectangle.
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
         * Gets the x coordinate of the top-left corner.
         * 
         * @return x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y coordinate of the top-left corner.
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