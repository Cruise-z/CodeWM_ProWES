#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * Handles snake movement, growth, and position tracking.
 */
class Snake {
public:
    /**
     * @brief Direction enum for snake movement.
     */
    enum class Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    };

    /**
     * @brief Constructs a new Snake object with default position and direction.
     */
    Snake();

    /**
     * @brief Gets the current position of the snake's head.
     * @return Position as a pair of integers (x, y).
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Sets the position of the snake's head.
     * @param position New position as a pair of integers (x, y).
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Gets the current direction of the snake.
     * @return Direction enum value.
     */
    Direction getDirection() const;

    /**
     * @brief Sets the direction of the snake.
     * @param direction New direction enum value.
     */
    void setDirection(Direction direction);

    /**
     * @brief Moves the snake one step in its current direction.
     * Updates the position of the snake's head.
     */
    void move();

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * The new segment is added at the position of the last segment.
     */
    void grow();

private:
    std::pair<int, int> position_;  ///< Current head position of the snake
    Direction direction_;           ///< Current movement direction of the snake
};

#endif // SNAKE_H