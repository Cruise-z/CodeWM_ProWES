#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and growth behavior.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake object.
     * 
     * Initializes the snake with a default starting position and direction.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's head position based on its current direction.
     * The body segments follow the head position.
     */
    void move();

    /**
     * @brief Makes the snake grow by adding a new segment.
     * 
     * Increases the snake's length by one segment at its tail.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x and y coordinates of the snake's head.
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Gets all positions of the snake's body segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector containing all body segment positions.
     */
    std::vector<std::pair<int, int>> getBodyPositions() const;

    /**
     * @brief Sets the direction the snake should move.
     * 
     * @param direction The new direction for the snake (1=up, 2=right, 3=down, 4=left).
     */
    void setDirection(int direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return int The current direction (1=up, 2=right, 3=down, 4=left).
     */
    int getDirection() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return bool True if the snake has collided with itself, false otherwise.
     */
    bool checkSelfCollision() const;

private:
    std::vector<std::pair<int, int>> body_; ///< Vector storing all body segment positions
    int direction_; ///< Current direction of movement (1=up, 2=right, 3=down, 4=left)
    static const int DEFAULT_LENGTH; ///< Default initial length of the snake
    static const int DEFAULT_X; ///< Default initial x coordinate
    static const int DEFAULT_Y; ///< Default initial y coordinate
    static const int DEFAULT_DIRECTION; ///< Default initial direction
};

#endif // SNAKE_H