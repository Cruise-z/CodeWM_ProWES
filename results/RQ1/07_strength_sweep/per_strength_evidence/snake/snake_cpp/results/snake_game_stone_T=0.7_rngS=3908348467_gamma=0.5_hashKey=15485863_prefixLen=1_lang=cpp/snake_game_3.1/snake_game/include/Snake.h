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
     * @brief Increases the length of the snake by adding a new segment.
     * 
     * This method is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Sets the direction of the snake's movement.
     * 
     * @param direction A pair representing the x and y components of the movement vector.
     */
    void setDirection(std::pair<int, int> direction);

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return A pair representing the x and y coordinates of the head position.
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Gets all positions of the snake segments.
     * 
     * @return A vector of pairs representing the positions of all segments.
     */
    std::vector<std::pair<int, int>> getPositions() const;

private:
    /// The body segments of the snake, stored as (x, y) coordinates
    std::vector<std::pair<int, int>> segments_;
    
    /// The current direction of movement as (dx, dy) where dx and dy are -1, 0, or 1
    std::pair<int, int> direction_;
};

#endif // SNAKE_H