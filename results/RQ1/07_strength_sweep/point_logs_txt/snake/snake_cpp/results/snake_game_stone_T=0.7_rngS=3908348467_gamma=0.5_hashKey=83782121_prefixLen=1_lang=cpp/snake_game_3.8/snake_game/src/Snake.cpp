#include "Snake.h"
#include <utility>

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake at position (0, 0)
 */
Snake::Snake()
    : x_(0), y_(0), length_(1) {
}

/**
 * @brief Destroy the Snake object
 */
Snake::~Snake() = default;

/**
 * @brief Move the snake by specified offset
 * 
 * @param dx Change in x position
 * @param dy Change in y position
 */
void Snake::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Grow the snake by adding a segment
 * 
 * This method adds a new segment to the snake's body.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Get the current x position of the snake's head
 * 
 * @return int Current x position
 */
int Snake::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the snake's head
 * 
 * @return int Current y position
 */
int Snake::getY() const {
    return y_;
}

/**
 * @brief Set the position of the snake's head
 * 
 * @param x New x position
 * @param y New y position
 */
void Snake::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}