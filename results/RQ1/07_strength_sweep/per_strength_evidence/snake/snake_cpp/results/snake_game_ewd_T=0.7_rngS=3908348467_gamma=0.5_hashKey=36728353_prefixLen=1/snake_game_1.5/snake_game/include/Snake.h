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
     * The snake's body follows the head position.
     */
    void move();

    /**
     * @brief Grow the snake by one unit.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     * This method is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x,y coordinates of the snake's head.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the snake's head position.
     * 
     * @param position The new position as x,y coordinates.
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Get the current length of the snake.
     * 
     * @return int The number of segments in the snake.
     */
    int getLength() const;

    /**
     * @brief Get the snake's body segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing all body positions.
     */
    std::vector<std::pair<int, int>> getBody() const;

    /**
     * @brief Set the direction the snake should move next.
     * 
     * @param direction The new direction as x,y offset (e.g., {1,0} for right).
     */
    void setDirection(const std::pair<int, int>& direction);

    /**
     * @brief Get the current movement direction of the snake.
     * 
     * @return std::pair<int, int> The direction vector as x,y offset.
     */
    std::pair<int, int> getDirection() const;

private:
    std::vector<std::pair<int, int>> body_;     ///< Snake body segments, head is at index 0
    std::pair<int, int> direction_;            ///< Current movement direction
    static const int INITIAL_LENGTH = 3;       ///< Default initial snake length
    static const std::pair<int, int> INITIAL_DIRECTION; ///< Default initial direction (right)
};

#endif // SNAKE_H