/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    /** The width of the map */
    private static final int WIDTH = 800;
    
    /** The height of the map */
    private static final int HEIGHT = 600;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle with x, y, width, and height.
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
         * Constructor for the Rectangle class.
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
         * Gets the x coordinate of the rectangle's top-left corner.
         *
         * @return the x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y coordinate of the rectangle's top-left corner.
         *
         * @return the y coordinate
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