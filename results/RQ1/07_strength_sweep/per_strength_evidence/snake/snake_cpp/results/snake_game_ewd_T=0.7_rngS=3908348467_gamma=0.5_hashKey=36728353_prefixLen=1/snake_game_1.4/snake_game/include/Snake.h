#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents a snake in the game
 * 
 * This class manages the snake's position, direction, and growth behavior.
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
     * @brief Move the snake one step in its current direction
     * 
     * Updates the snake's position based on its current direction.
     * The tail segment is removed, and a new head segment is added.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment at the tail
     * 
     * Increases the snake's length by one segment. This is typically called
     * when the snake consumes food.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return std::pair<int, int> The x,y coordinates of the snake's head
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Get the current length of the snake
     * 
     * @return int The number of segments in the snake
     */
    int getLength() const;

    /**
     * @brief Set the snake's current direction
     * 
     * @param direction A pair representing the direction (dx, dy)
     */
    void setDirection(std::pair<int, int> direction);

    /**
     * @brief Get the snake's current direction
     * 
     * @return std::pair<int, int> The current direction (dx, dy)
     */
    std::pair<int, int> getDirection() const;

    /**
     * @brief Set the snake's starting position
     * 
     * @param position The initial position (x, y) of the snake's head
     */
    void setPosition(std::pair<int, int> position);

private:
    std::vector<std::pair<int, int>> body_; ///< The snake's body segments
    std::pair<int, int> direction_;         ///< The snake's movement direction
};

#endif // SNAKE_H