/**
 * Map class represents the game map boundaries.
 * It provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private final Rectangle boundaries;

    /**
     * Constructor initializes the map boundaries.
     */
    public Map() {
        this.boundaries = new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }

    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return this.boundaries;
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
         * Constructor to create a rectangle with specified parameters.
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
            return this.x;
        }

        /**
         * Gets the y-coordinate of the top-left corner.
         * 
         * @return y-coordinate
         */
        public int getY() {
            return this.y;
        }

        /**
         * Gets the width of the rectangle.
         * 
         * @return width
         */
        public int getWidth() {
            return this.width;
        }

        /**
         * Gets the height of the rectangle.
         * 
         * @return height
         */
        public int getHeight() {
            return this.height;
        }
    }
}