#include "Snake.h"

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default position at (0, 0).
 */
Snake::Snake() : x_(0), y_(0), length_(1) {}

/**
 * @brief Moves the snake one step in the specified direction.
 * 
 * @param dx The change in x-coordinate (typically -1, 0, or 1).
 * @param dy The change in y-coordinate (typically -1, 0, or 1).
 */
void Snake::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * 
 * This method is typically called when the snake consumes food.
 */
void Snake::grow() {
    length_++;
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