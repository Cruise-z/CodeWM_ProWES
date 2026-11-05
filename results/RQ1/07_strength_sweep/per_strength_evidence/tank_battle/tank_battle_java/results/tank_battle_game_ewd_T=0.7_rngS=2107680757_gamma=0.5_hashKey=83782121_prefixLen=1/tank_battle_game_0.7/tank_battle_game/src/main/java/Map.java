/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle bounds = getBoundaries();
        return bounds.contains(x, y);
    }
    
    /**
     * Checks if a rectangle is fully contained within the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle is fully within map boundaries, false otherwise
     */
    public boolean isFullyWithinBounds(Rectangle rect) {
        Rectangle bounds = getBoundaries();
        return bounds.contains(rect);
    }
    
    /**
     * Rectangle class to represent boundaries.
     * This is a simple implementation for the purpose of this exercise.
     */
    public static class Rectangle {
        private int x;
        private int y;
        private int width;
        private int height;
        
        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        public boolean contains(int x, int y) {
            return x >= this.x && x < this.x + this.width && 
                   y >= this.y && y < this.y + this.height;
        }
        
        public boolean contains(Rectangle other) {
            return other.x >= this.x && 
                   other.x + other.width <= this.x + this.width &&
                   other.y >= this.y && 
                   other.y + other.height <= this.y + this.height;
        }
        
        // Getters
        public int getX() { return x; }
        public int getY() { return y; }
        public int getWidth() { return width; }
        public int getHeight() { return height; }
    }
}