#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake is composed of a series of segments and can move in four directions.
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
     * The head moves one position forward, and the tail segment is removed.
     * If the snake grows, the tail segment is not removed.
     */
    void move();

    /**
     * @brief Makes the snake grow by adding a new segment at the tail.
     * 
     * This is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Sets the current direction of the snake.
     * 
     * @param direction The new direction for the snake.
     */
    void setDirection(Direction direction);

    /**
     * @brief Gets the current direction of the snake.
     * 
     * @return The current direction of the snake.
     */
    Direction getDirection() const;

    /**
     * @brief Gets the position of the snake's head.
     * 
     * @return The coordinates of the snake's head as a pair (x, y).
     */
    std::pair<int, int> getHeadPosition() const;

    /**
     * @brief Gets all positions of the snake's body segments.
     * 
     * @return A vector containing all body segment positions.
     */
    const std::vector<std::pair<int, int>>& getBody() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return True if the snake's head has collided with any body segment, false otherwise.
     */
    bool checkSelfCollision() const;

private:
    /**
     * @brief The body segments of the snake, stored as (x, y) coordinates.
     */
    std::vector<std::pair<int, int>> body_;

    /**
     * @brief The current direction of the snake.
     */
    Direction direction_;

    /**
     * @brief The initial size of the snake.
     */
    static constexpr int kInitialSize = 3;
};

#endif // SNAKE_H