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
 * @brief Represents the snake entity in the game
 * 
 * The Snake class handles the snake's movement, growth, and position tracking.
 * It maintains the snake's body segments and provides methods to control its behavior.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Destroy the Snake object
     */
    ~Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * Updates the snake's head position based on the given direction.
     * The body segments follow the head's movement.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grow the snake by adding a new segment
     * 
     * Increases the snake's length by one segment, typically called when the snake eats food.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return Position The current head position
     */
    Position get_position() const;

    /**
     * @brief Get the current length of the snake
     * 
     * @return size_t The number of segments in the snake
     */
    size_t get_length() const;

    /**
     * @brief Reset the snake to its initial state
     * 
     * Clears the snake's body and resets it to the default starting position and length.
     */
    void reset();

private:
    /// @brief Vector storing the positions of all snake segments
    std::vector<Position> body_;
    
    /// @brief Current direction of snake movement
    Direction current_direction_;
};

#endif // SNAKE_H