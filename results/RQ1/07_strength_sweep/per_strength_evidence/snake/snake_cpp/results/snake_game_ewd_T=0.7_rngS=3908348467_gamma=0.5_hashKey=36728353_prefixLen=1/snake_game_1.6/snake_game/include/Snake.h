#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, length, and movement logic.
 * It handles snake growth when food is consumed and provides methods for
 * moving the snake in different directions.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object.
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Move the snake one step in the current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The snake grows when it consumes food.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment.
     * 
     * Increases the snake's length by one segment. This is typically called
     * when the snake consumes food.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x and y coordinates of the snake's head.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the snake's head.
     * 
     * @param position The new position as a pair of x and y coordinates.
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Get the current length of the snake.
     * 
     * @return int The number of segments in the snake.
     */
    int getLength() const;

    /**
     * @brief Get the current direction of the snake.
     * 
     * @return std::pair<int, int> The direction vector as a pair of dx and dy.
     */
    std::pair<int, int> getDirection() const;

    /**
     * @brief Set the direction of the snake.
     * 
     * @param direction The new direction as a pair of dx and dy.
     */
    void setDirection(const std::pair<int, int>& direction);

private:
    std::pair<int, int> position_;  ///< Current head position of the snake
    std::pair<int, int> direction_; ///< Current movement direction of the snake
    int length_;                    ///< Current length of the snake
    std::vector<std::pair<int, int>> body_; ///< Positions of all snake segments
};

#endif // SNAKE_H