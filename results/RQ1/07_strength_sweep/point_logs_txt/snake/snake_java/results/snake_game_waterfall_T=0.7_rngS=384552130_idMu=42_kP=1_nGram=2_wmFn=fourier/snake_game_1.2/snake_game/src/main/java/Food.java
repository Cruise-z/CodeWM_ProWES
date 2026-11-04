/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food on the game map.
 */
public class Food {
    /** The current position of the food */
    private Position position;

    /**
     * Constructor for the Food class.
     * Initializes the food at a default position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }

    /**
     * Generates a new position for the food on the game map.
     * The new position is randomly selected within the map boundaries
     * and ensures it doesn't overlap with the snake's body.
     *
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't collide with the snake's body
        // For now, we'll set a simple default position
        this.position = new Position(5, 5);
    }

    /**
     * Consumes the food, which typically means removing it from the game
     * or marking it as eaten. In this simple implementation, we just
     * reset the position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger additional logic
        // For now, we simply reset the position
        this.position = new Position(-1, -1); // Mark as consumed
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
     * Class representing a position on the game map.
     */
    public static class Position {
        private int x;
        private int y;

        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }

        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}