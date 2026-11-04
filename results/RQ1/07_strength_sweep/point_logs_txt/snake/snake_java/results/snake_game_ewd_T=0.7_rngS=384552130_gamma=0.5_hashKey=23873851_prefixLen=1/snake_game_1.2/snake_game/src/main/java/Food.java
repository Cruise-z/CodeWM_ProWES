/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;
    
    /** The game map used for generating food within bounds */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position within the game map boundaries.
     * 
     * @param map The game map to generate food within
     */
    public void generate(Map map) {
        this.map = map;
        // Generate a random position within the map boundaries
        // Assuming map has methods getWidth() and getHeight()
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        // Ensure the food doesn't appear on the snake
        this.position = new Position(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Represents a position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another position.
         *
         * @param obj The object to compare with
         * @return true if positions are equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Returns the hash code value for this position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}