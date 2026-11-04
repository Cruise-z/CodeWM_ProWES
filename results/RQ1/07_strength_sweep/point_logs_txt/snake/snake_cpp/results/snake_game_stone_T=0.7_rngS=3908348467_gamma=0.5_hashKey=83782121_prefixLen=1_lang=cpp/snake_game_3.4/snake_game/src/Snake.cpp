#include "Snake.h"

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake at position (0, 0) with length 1
 */
Snake::Snake()
    : x_(0), y_(0), length_(1) {
}

/**
 * @brief Destroy the Snake object
 */
Snake::~Snake() = default;

/**
 * @brief Move the snake in the specified direction
 * 
 * @param dx Change in x position
 * @param dy Change in y position
 */
void Snake::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Grow the snake by adding a segment at the tail
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Get the current x position of the snake's head
 * 
 * @return int The x coordinate
 */
int Snake::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the snake's head
 * 
 * @return int The y coordinate
 */
int Snake::getY() const {
    return y_;
}

/**
 * @brief Set the position of the snake's head
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Snake::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the length of the snake
 * 
 * @return int The number of segments in the snake
 */
int Snake::getLength() const {
    return length_;
}