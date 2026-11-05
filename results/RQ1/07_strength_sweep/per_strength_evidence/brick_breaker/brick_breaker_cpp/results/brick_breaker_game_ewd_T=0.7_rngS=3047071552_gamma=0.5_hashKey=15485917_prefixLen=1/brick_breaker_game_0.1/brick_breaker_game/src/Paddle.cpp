#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position at bottom center (0, 0)
 * and default dimensions (width: 100, height: 20) with speed 5.0f.
 */
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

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
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to the left by its speed.
 */
void Paddle::moveLeft() {
    x_ -= speed_;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to the right by its speed.
 */
void Paddle::moveRight() {
    x_ += speed_;
}

/**
 * @brief Get the left edge of the paddle
 * 
 * @return float X coordinate of the left edge
 */
float Paddle::getLeftEdge() const {
    return x_;
}

/**
 * @brief Get the right edge of the paddle
 * 
 * @return float X coordinate of the right edge
 */
float Paddle::getRightEdge() const {
    return x_ + width_;
}

/**
 * @brief Get the top edge of the paddle
 * 
 * @return float Y coordinate of the top edge
 */
float Paddle::getTopEdge() const {
    return y_;
}

/**
 * @brief Get the bottom edge of the paddle
 * 
 * @return float Y coordinate of the bottom edge
 */
float Paddle::getBottomEdge() const {
    return y_ + height_;
}