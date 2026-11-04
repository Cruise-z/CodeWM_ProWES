#include "Snake.h"

/**
 * @brief Construct a new Snake object
 */
Snake::Snake()
    : length_(1),
      x_(0),
      y_(0) {
}

/**
 * @brief Move the snake in the current direction
 * 
 * Updates the snake's position based on its current direction.
 * For simplicity, we assume the snake moves right by default.
 */
void Snake::move() {
    // Simple movement: move one step to the right
    x_++;
}

/**
 * @brief Grow the snake by one segment
 * 
 * Increases the snake's length by adding a new segment at the tail.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Get the current length of the snake
 * 
 * @return int The number of segments in the snake
 */
int Snake::getLength() const {
    return length_;
}

/**
 * @brief Set the snake's position
 * 
 * @param x The x coordinate of the snake's head
 * @param y The y coordinate of the snake's head
 */
void Snake::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the snake's current x position
 * 
 * @return int The x coordinate of the snake's head
 */
int Snake::getX() const {
    return x_;
}

/**
 * @brief Get the snake's current y position
 * 
 * @return int The y coordinate of the snake's head
 */
int Snake::getY() const {
    return y_;
}