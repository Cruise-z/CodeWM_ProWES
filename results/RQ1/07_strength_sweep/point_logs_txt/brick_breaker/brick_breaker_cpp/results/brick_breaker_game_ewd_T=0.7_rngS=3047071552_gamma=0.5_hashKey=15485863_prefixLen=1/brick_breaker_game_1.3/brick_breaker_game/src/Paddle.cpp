#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * @param x Initial x coordinate of the top-left corner
 * @param y Initial y coordinate of the top-left corner
 * @param width Width of the paddle (default: 100)
 * @param height Height of the paddle (default: 20)
 */
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's x position to move it left by a fixed amount.
 */
void Paddle::moveLeft() {
    // Move left by 20 pixels
    x_ -= 20;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's x position to move it right by a fixed amount.
 */
void Paddle::moveRight() {
    // Move right by 20 pixels
    x_ += 20;
}

/**
 * @brief Get the current x coordinate
 * 
 * @return int The x coordinate of the paddle's top-left corner
 */
int Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return int The y coordinate of the paddle's top-left corner
 */
int Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return int The width of the paddle
 */
int Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return int The height of the paddle
 */
int Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New x coordinate of the top-left corner
 * @param y New y coordinate of the top-left corner
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}