#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake in the game
 * 
 * This class manages the snake's position, direction, and growth behavior.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     */
    Snake();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return std::pair<int, int> Position of the snake's head
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Set the position of the snake's head
     * 
     * @param position New position for the snake's head
     */
    void setPosition(const std::pair<int, int>& position);

    /**
     * @brief Get the direction the snake is moving
     * 
     * @return std::pair<int, int> Direction vector (e.g., {1, 0} for right)
     */
    std::pair<int, int> getDirection() const;

    /**
     * @brief Set the direction the snake is moving
     * 
     * @param direction New direction vector
     */
    void setDirection(const std::pair<int, int>& direction);

    /**
     * @brief Move the snake one step in its current direction
     * 
     * Updates the snake's head position based on its current direction.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment at the tail
     * 
     * This method adds a new segment to the snake, typically called when
     * the snake consumes food.
     */
    void grow();

    /**
     * @brief Get the length of the snake
     * 
     * @return int Number of segments in the snake
     */
    int getLength() const;

private:
    // Current position of the snake's head
    std::pair<int, int> position_;

    // Direction the snake is currently moving
    std::pair<int, int> direction_;

    // Snake body segments (head is at index 0)
    std::vector<std::pair<int, int>> body_;
};

#endif // SNAKE_H