/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    
    /** The width of the map */
    private static final int WIDTH = 800;
    
    /** The height of the map */
    private static final int HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return A rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, WIDTH, HEIGHT);
    }
    
    /**
     * A simple rectangle class to represent map boundaries.
     * This is a minimal implementation for the purpose of this exercise.
     */
    public static class Rectangle {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        /**
         * Constructor for Rectangle class.
         * 
         * @param x The x-coordinate of the top-left corner
         * @param y The y-coordinate of the top-left corner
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
         * Gets the x-coordinate of the top-left corner.
         * 
         * @return The x-coordinate
         */
        public int getX() {
            return x;
        }
        
        /**
         * Gets the y-coordinate of the top-left corner.
         * 
         * @return The y-coordinate
         */
        public int getY() {
            return y;
        }
        
        /**
         * Gets the width of the rectangle.
         * 
         * @return The width
         */
        public int getWidth() {
            return width;
        }
        
        /**
         * Gets the height of the rectangle.
         * 
         * @return The height
         */
        public int getHeight() {
            return height;
        }
    }
}