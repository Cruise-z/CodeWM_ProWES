/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return a Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
    
    /**
     * Inner class to represent a rectangle boundary.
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
            return this.x;
        }
        
        /**
         * Gets the y-coordinate of the top-left corner.
         * 
         * @return the y-coordinate
         */
        public int getY() {
            return this.y;
        }
        
        /**
         * Gets the width of the rectangle.
         * 
         * @return the width
         */
        public int getWidth() {
            return this.width;
        }
        
        /**
         * Gets the height of the rectangle.
         * 
         * @return the height
         */
        public int getHeight() {
            return this.height;
        }
    }
}