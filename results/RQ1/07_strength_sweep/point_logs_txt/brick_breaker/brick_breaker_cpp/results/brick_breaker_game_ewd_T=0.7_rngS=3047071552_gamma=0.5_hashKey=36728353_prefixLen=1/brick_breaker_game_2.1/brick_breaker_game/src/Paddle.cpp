#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * @param x Initial x coordinate of the paddle's left edge
 * @param y Initial y coordinate of the paddle's top edge
 * @param width Width of the paddle (default: 100.0f)
 * @param height Height of the paddle (default: 20.0f)
 */
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's x position to move it leftward.
 * This method should be called each frame when the player presses the left key.
 */
void Paddle::moveLeft() {
    x_ -= 5.0f; // Move left by 5 units
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's x position to move it rightward.
 * This method should be called each frame when the player presses the right key.
 */
void Paddle::moveRight() {
    x_ += 5.0f; // Move right by 5 units
}

/**
 * @brief Get the current x coordinate
 * 
 * @return float X coordinate of the paddle's left edge
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return float Y coordinate of the paddle's top edge
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the paddle width
 * 
 * @return float Width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the paddle height
 * 
 * @return float Height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the center x coordinate
 * 
 * @return float X coordinate of the paddle's center
 */
float Paddle::getCenterX() const {
    return x_ + width_ / 2.0f;
}

/**
 * @brief Get the center y coordinate
 * 
 * @return float Y coordinate of the paddle's center
 */
float Paddle::getCenterY() const {
    return y_ + height_ / 2.0f;
}