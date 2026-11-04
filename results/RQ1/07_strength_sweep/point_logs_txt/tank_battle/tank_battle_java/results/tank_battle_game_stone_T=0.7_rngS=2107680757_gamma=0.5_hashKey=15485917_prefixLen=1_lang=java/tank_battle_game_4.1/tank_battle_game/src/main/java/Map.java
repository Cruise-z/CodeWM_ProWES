/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Get the boundaries of the map.
     * This method returns the dimensions of the playable area.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle shape.
     * This is a simple implementation for map boundaries.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        /**
         * Constructor for the Rectangle class.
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
         * Get the x coordinate of the rectangle.
         *
         * @return x coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Get the y coordinate of the rectangle.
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