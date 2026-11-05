/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food on the game map.
 */
public class Food {
    // Position of the food on the game map
    private Position position;

    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates a new food position on the game map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random valid position
        // For simplicity, we'll place it at a fixed location
        this.position = new Position(5, 5);
    }

    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In a real implementation, this might reset or mark the food as consumed
        // For simplicity, we just leave the position as is
    }

    /**
     * Gets the current position of the food.
     * 
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Inner class to represent a position on the game map.
     */
    public static class Position {
        private final int x;
        private final int y;

        /**
         * Constructs a new Position object.
         * 
         * @param x the x-coordinate
         * @param y the y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        /**
         * Gets the x-coordinate.
         * 
         * @return the x-coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Gets the y-coordinate.
         * 
         * @return the y-coordinate
         */
        public int getY() {
            return y;
        }

        /**
         * Compares this Position with another object for equality.
         * 
         * @param obj the object to compare with
         * @return true if equal, false otherwise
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
         * Generates a hash code for this Position.
         * 
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}