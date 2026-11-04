#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake consists of a series of segments and can move in four directions.
 * It grows when it consumes food.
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
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the position of each segment based on the snake's movement.
     */
    void move();

    /**
     * @brief Makes the snake grow by adding a new segment at the tail.
     * 
     * This is called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Sets the current direction of the snake.
     * 
     * @param dir The new direction for the snake.
     */
    void setDirection(Direction dir);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return The current direction of the snake.
     */
    Direction getDirection() const;

    /**
     * @brief Gets the position of the snake's head.
     * 
     * @return A pair representing the x and y coordinates of the head.
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Gets all positions of the snake segments.
     * 
     * @return A vector of pairs representing the x and y coordinates of each segment.
     */
    std::vector<std::pair<int, int>> getPositions() const;

    /**
     * @brief Sets the initial position of the snake.
     * 
     * @param position The initial position as a pair of coordinates.
     */
    void setPosition(std::pair<int, int> position);

private:
    /** @brief The current direction of the snake. */
    Direction direction_;

    /** @brief Vector storing the positions of all snake segments. */
    std::vector<std::pair<int, int>> positions_;
};

#endif // SNAKE_H