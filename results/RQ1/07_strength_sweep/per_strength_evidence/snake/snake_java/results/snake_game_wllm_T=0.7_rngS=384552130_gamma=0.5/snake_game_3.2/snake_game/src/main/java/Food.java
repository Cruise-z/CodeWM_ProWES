/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Position position;

    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates a new position for the food on the game map.
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation (in a real implementation, this would be more sophisticated)
        int newX = (int) (Math.random() * maxX);
        int newY = (int) (Math.random() * maxY);
        
        this.position = new Position(newX, newY);
    }

    /**
     * Consumes the food, which is called when the snake eats it.
     * In this implementation, we just mark it as consumed by resetting its position.
     * The actual removal happens in the game logic.
     */
    public void consume() {
        // For simplicity, we don't actually remove the food here
        // Instead, we let the game logic handle the removal after consumption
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
     * Sets the position of the food.
     * 
     * @param position The new position of the food
     */
    public void setPosition(Position position) {
        this.position = position;
    }

    /**
     * Class representing a position in the game grid.
     */
    public static class Position {
        private int x;
        private int y;

        /**
         * Constructor for Position.
         * 
         * @param x The x coordinate
         * @param y The y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        /**
         * Gets the x coordinate.
         * 
         * @return The x coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Gets the y coordinate.
         * 
         * @return The y coordinate
         */
        public int getY() {
            return y;
        }

        /**
         * Checks if this position equals another position.
         * 
         * @param obj The other position to compare with
         * @return True if positions are equal, false otherwise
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
         * Returns a hash code value for the position.
         * 
         * @return The hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}