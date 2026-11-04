#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Forward declaration to avoid circular dependencies
struct Position {
    int32_t x;
    int32_t y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int32_t x, int32_t y) : x(x), y(y) {}
    
    // Equality operator for comparison
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

class Snake {
public:
    /**
     * Constructs a new Snake instance.
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * Moves the snake in the specified direction.
     * Updates the snake's head position based on the given direction.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * Grows the snake by adding a new segment at the tail.
     * Increases the snake's length by one segment.
     */
    void grow();

    /**
     * Gets the current position of the snake's head.
     * 
     * @return The position of the snake's head
     */
    Position getHeadPosition() const;

    /**
     * Gets the current position of the snake's tail.
     * 
     * @return The position of the snake's tail
     */
    Position getTailPosition() const;

    /**
     * Gets the current length of the snake.
     * 
     * @return The number of segments in the snake
     */
    size_t getLength() const;

    /**
     * Sets the position of the snake's head.
     * 
     * @param position The new head position
     */
    void setPosition(const Position& position);

    /**
     * Checks if the snake has collided with itself.
     * 
     * @return True if the snake has collided with itself, false otherwise
     */
    bool checkSelfCollision() const;

private:
    /**
     * The body segments of the snake.
     * Each segment represents a position on the game map.
     */
    std::vector<Position> body_;

    /**
     * The current direction the snake is moving.
     */
    Direction current_direction_;
};

#endif // SNAKE_H