/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map properties
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int BORDER_SIZE = 10;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area within the map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(BORDER_SIZE, BORDER_SIZE, 
                           DEFAULT_WIDTH - 2 * BORDER_SIZE, 
                           DEFAULT_HEIGHT - 2 * BORDER_SIZE);
    }
    
    /**
     * Inner class to represent a rectangle with position and size.
     * This is a simple implementation for the map boundaries.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor for the Rectangle class.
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