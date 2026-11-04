#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the direction of snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a point on the game grid.
 */
struct Point {
    int x;
    int y;
    
    Point(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement.
 * It provides methods to move the snake, grow its body, and retrieve
 * information about its current state.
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
     * @brief Move the snake in the specified direction.
     * 
     * Updates the snake's position based on the given direction.
     * The snake's body follows the head position.
     * 
     * @param direction The direction to move the snake.
     */
    void move(Direction direction);

    /**
     * @brief Grow the snake by adding a new segment.
     * 
     * Increases the snake's length by one segment. The new segment
     * is added at the tail position.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head.
     * 
     * @return The position of the snake's head as a Point.
     */
    Point getPosition() const;

    /**
     * @brief Set the position of the snake's head.
     * 
     * @param position The new position for the snake's head.
     */
    void setPosition(const Point& position);

    /**
     * @brief Get the current length of the snake.
     * 
     * @return The number of segments in the snake.
     */
    size_t getLength() const;

private:
    std::vector<Point> body_;  ///< The snake's body segments
    Direction current_direction_;  ///< The direction the snake is currently moving
};

#endif // SNAKE_H