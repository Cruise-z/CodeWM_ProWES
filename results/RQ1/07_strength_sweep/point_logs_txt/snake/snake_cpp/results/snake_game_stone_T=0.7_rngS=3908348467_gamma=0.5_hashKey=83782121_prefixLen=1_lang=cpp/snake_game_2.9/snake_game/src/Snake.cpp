#include "Snake.h"

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake at position (0, 0).
 */
Snake::Snake() : x_(0), y_(0) {}

/**
 * @brief Moves the snake by the specified offset.
 * 
 * @param dx The change in x position.
 * @param dy The change in y position.
 */
void Snake::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Grows the snake by adding a new segment.
 * 
 * The new segment is added at the tail of the snake.
 */
void Snake::grow() {
    // For simplicity, we're not actually implementing growth logic here
    // In a full implementation, this would add a new segment to the snake
    // For now, we just ensure the function exists as per the interface
}

/**
 * @brief Gets the current x position of the snake's head.
 * 
 * @return The x coordinate of the snake's head.
 */
int Snake::getX() const {
    return x_;
}

/**
 * @brief Gets the current y position of the snake's head.
 * 
 * @return The y coordinate of the snake's head.
 */
int Snake::getY() const {
    return y_;
}

/**
 * @brief Sets the position of the snake's head.
 * 
 * @param x The new x coordinate.
 * @param y The new y coordinate.
 */
void Snake::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}