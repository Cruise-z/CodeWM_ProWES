/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    /** The width of the map */
    private static final int WIDTH = 800;
    
    /** The height of the map */
    private static final int HEIGHT = 600;
    
    /** The x coordinate of the map's left boundary */
    private static final int LEFT_BOUNDARY = 0;
    
    /** The y coordinate of the map's top boundary */
    private static final int TOP_BOUNDARY = 0;
    
    /** The x coordinate of the map's right boundary */
    private static final int RIGHT_BOUNDARY = WIDTH;
    
    /** The y coordinate of the map's bottom boundary */
    private static final int BOTTOM_BOUNDARY = HEIGHT;
    
    /**
     * Get the boundaries of the map as a rectangle.
     * This method returns the rectangular boundaries of the game map.
     *
     * @return a rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(LEFT_BOUNDARY, TOP_BOUNDARY, WIDTH, HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle.
     * This is a simple implementation for map boundaries.
     */
    public static class Rectangle {
        /** The x coordinate of the rectangle's top-left corner */
        private final int x;
        
        /** The y coordinate of the rectangle's top-left corner */
        private final int y;
        
        /** The width of the rectangle */
        private final int width;
        
        /** The height of the rectangle */
        private final int height;
        
        /**
         * Constructor for Rectangle.
         *
         * @param x the x coordinate of the top-left corner
         * @param y the y coordinate of the top-left corner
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
         * Get the x coordinate of the rectangle's top-left corner.
         *
         * @return the x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Get the y coordinate of the rectangle's top-left corner.
         *
         * @return the y coordinate
         */
        public int getY() {
            return y;
        }
        
        /**
         * Get the width of the rectangle.
         *
         * @return the width
         */
        public int getWidth() {
            return width;
        }
        
        /**
         * Get the height of the rectangle.
         *
         * @return the height
         */
        public int getHeight() {
            return height;
        }
    }
}