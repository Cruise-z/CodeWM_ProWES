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
    
    Point(int x_val, int y_val) : x(x_val), y(y_val) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, direction, and growth logic.
 * It provides methods for moving the snake and growing its body.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object.
     * 
     * Initializes the snake with a default position and direction.
     */
    Snake();

    /**
     * @brief Move the snake in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The snake's body follows the head position.
     */
    void move();

    /**
     * @brief Grow the snake by adding a new segment.
     * 
     * Increases the snake's length by one segment. The new segment is added
     * at the tail position.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head.
     * 
     * @return Point representing the head position
     */
    Point getPosition() const;

    /**
     * @brief Set the position of the snake's head.
     * 
     * @param position New head position
     */
    void setPosition(const Point& position);

    /**
     * @brief Get the current direction of the snake.
     * 
     * @return Direction enum value
     */
    Direction getDirection() const;

    /**
     * @brief Set the direction of the snake.
     * 
     * @param direction New direction
     */
    void setDirection(const Direction& direction);

    /**
     * @brief Get the current length of the snake.
     * 
     * @return int representing the snake length
     */
    int getLength() const;

private:
    Point head_position_;   ///< Current position of the snake's head
    Direction direction_;   ///< Current direction of movement
    std::vector<Point> body_; ///< Body segments (excluding head)
    int length_;            ///< Current length of the snake
};

#endif // SNAKE_H