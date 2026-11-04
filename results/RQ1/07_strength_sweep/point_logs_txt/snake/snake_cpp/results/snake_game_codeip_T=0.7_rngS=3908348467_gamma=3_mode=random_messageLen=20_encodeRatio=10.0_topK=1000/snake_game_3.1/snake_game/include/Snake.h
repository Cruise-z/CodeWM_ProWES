#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"  // For Position definition

/**
 * @brief Direction enumeration for snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a position on the game grid
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Snake entity that handles movement and growth
 * 
 * The Snake class manages the snake's position, direction, and length.
 * It provides methods for moving the snake, growing its body, and 
 * retrieving current state information.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object at position (0, 0)
     */
    Snake();

    /**
     * @brief Destroy the Snake object
     */
    ~Snake();

    /**
     * @brief Move the snake one step in its current direction
     * 
     * Updates the snake's head position based on its current direction.
     * The body follows the head's movement.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment at the tail
     * 
     * Increases the snake's length by one segment. The new segment
     * is added at the current tail position.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return Position of the snake's head
     */
    Position get_position() const;

    /**
     * @brief Get the current length of the snake
     * 
     * @return Length of the snake (number of segments)
     */
    size_t get_length() const;

    /**
     * @brief Set the direction of the snake's movement
     * 
     * @param dir New direction for the snake
     */
    void set_direction(Direction dir);

    /**
     * @brief Get the current direction of the snake
     * 
     * @return Current direction of the snake
     */
    Direction get_direction() const;

private:
    // Snake properties
    std::vector<Position> body_;  // Snake body segments
    Direction direction_;         // Current movement direction
    size_t length_;               // Current length of the snake
};

#endif // SNAKE_H