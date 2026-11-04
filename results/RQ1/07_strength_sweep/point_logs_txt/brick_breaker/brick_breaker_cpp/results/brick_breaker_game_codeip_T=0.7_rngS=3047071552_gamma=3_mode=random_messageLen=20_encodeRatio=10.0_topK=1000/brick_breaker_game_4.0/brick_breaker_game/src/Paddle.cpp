#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position (0, 0) and size (100, 20).
 */
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f) {}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float X coordinate
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float Y coordinate
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float Width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float Height
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle horizontally
 * 
 * Updates the paddle's X position by the specified amount.
 * 
 * @param deltaX Change in X position
 */
void Paddle::moveHorizontal(float deltaX) {
    x_ += deltaX;
}

/**
 * @brief Move the paddle vertically
 * 
 * Updates the paddle's Y position by the specified amount.
 * 
 * @param deltaY Change in Y position
 */
void Paddle::moveVertical(float deltaY) {
    y_ += deltaY;
}