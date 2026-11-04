/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    /** The width of the map */
    private static final int MAP_WIDTH = 800;
    
    /** The height of the map */
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle with x, y, width, and height.
     */
    public static class Rectangle {
        /** The x coordinate of the rectangle */
        private int x;
        
        /** The y coordinate of the rectangle */
        private int y;
        
        /** The width of the rectangle */
        private int width;
        
        /** The height of the rectangle */
        private int height;
        
        /**
         * Constructor for Rectangle.
         *
         * @param x the x coordinate
         * @param y the y coordinate
         * @param width the width
         * @param height the height
         */
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        /**
         * Gets the x coordinate.
         *
         * @return the x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y coordinate.
         *
         * @return the y coordinate
         */
        public int getY() {
            return y;
        }
        
        /**
         * Gets the width.
         *
         * @return the width
         */
        public int getWidth() {
            return width;
        }
        
        /**
         * Gets the height.
         *
         * @return the height
         */
        public int getHeight() {
            return height;
        }
    }
}