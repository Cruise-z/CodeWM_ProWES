#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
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
     * @brief Default constructor for Snake.
     */
    Snake();

    /**
     * @brief Move the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment at the tail.
     * 
     * Increases the snake's length by one segment.
     */
    void grow();

    /**
     * @brief Set the direction of the snake.
     * 
     * @param direction New direction for the snake.
     */
    void setDirection(Direction direction);

    /**
     * @brief Get the current direction of the snake.
     * 
     * @return Current direction of the snake.
     */
    Direction getDirection() const;

    /**
     * @brief Get the position of the snake's head.
     * 
     * @return Pair representing (x, y) coordinates of the head.
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Get all positions of the snake segments.
     * 
     * @return Vector of pairs representing (x, y) coordinates of each segment.
     */
    std::vector<std::pair<int, int>> getPositions() const;

    /**
     * @brief Check if the snake collides with itself.
     * 
     * @return True if snake collides with itself, false otherwise.
     */
    bool collidesWithSelf() const;

private:
    /**
     * @brief Current direction of the snake.
     */
    Direction direction_;

    /**
     * @brief Vector storing all positions of the snake segments.
     */
    std::vector<std::pair<int, int>> positions_;
};

#endif // SNAKE_H