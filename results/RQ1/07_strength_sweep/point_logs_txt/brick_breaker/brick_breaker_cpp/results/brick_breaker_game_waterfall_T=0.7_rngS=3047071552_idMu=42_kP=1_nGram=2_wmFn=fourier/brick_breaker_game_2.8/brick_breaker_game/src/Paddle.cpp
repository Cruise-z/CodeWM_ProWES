#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters
 */
Paddle::Paddle()
    : x_(0.0f), y_(0.0f), width_(10.0f), height_(50.0f), speed_(1.0f) {}

/**
 * @brief Construct a new Paddle object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Width of the paddle
 * @param height Height of the paddle
 */
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), speed_(1.0f) {}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float X position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float Y position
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
 * @param x New X position
 * @param y New Y position
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle up
 * 
 * Updates the paddle's Y position to move it upward
 */
void Paddle::moveUp() {
    y_ -= speed_;
}

/**
 * @brief Move the paddle down
 * 
 * Updates the paddle's Y position to move it downward
 */
void Paddle::moveDown() {
    y_ += speed_;
}

/**
 * @brief Set the paddle's speed
 * 
 * @param speed New speed value
 */
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}

/**
 * @brief Get the current speed of the paddle
 * 
 * @return float Current speed
 */
float Paddle::getSpeed() const {
    return speed_;
}