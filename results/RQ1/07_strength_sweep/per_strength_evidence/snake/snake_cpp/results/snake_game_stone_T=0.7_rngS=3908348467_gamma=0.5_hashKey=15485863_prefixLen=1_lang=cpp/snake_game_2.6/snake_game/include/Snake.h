#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake is composed of a series of segments and can move, grow, and change direction.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default properties.
     * 
     * Initializes the snake with a starting position and direction.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the position of each segment of the snake based on its current direction.
     * The head moves forward while the tail follows.
     */
    void move();

    /**
     * @brief Makes the snake grow by adding a new segment at the end.
     * 
     * This method is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Sets the direction of the snake.
     * 
     * @param direction The new direction for the snake (e.g., up, down, left, right).
     */
    void setDirection(const std::pair<int, int>& direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return The current direction of the snake as a pair of integers.
     */
    std::pair<int, int> getDirection() const;

    /**
     * @brief Gets the position of the snake's head.
     * 
     * @return The coordinates of the snake's head as a pair of integers.
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Gets all positions of the snake's segments.
     * 
     * @return A vector containing the positions of all segments.
     */
    std::vector<std::pair<int, int>> getPositions() const;

private:
    /// The body segments of the snake, stored as coordinates
    std::vector<std::pair<int, int>> segments_;

    /// The current direction of the snake (dx, dy)
    std::pair<int, int> direction_;

    /// The length of the snake
    size_t length_;
};

#endif // SNAKE_H