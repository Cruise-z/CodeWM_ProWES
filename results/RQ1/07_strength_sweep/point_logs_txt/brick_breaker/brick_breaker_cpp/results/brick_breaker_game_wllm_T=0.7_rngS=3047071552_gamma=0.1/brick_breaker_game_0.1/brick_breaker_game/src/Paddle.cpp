#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default position
 */
Paddle::Paddle()
    : x_(0.0f) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward.
 * This method should be called when the player presses the left arrow key.
 */
void Paddle::moveLeft() {
    x_ -= 10.0f;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward.
 * This method should be called when the player presses the right arrow key.
 */
void Paddle::moveRight() {
    x_ += 10.0f;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x The x-coordinate of the paddle's position
 */
void Paddle::setPosition(float x) {
    x_ = x;
}

/**
 * @brief Get the paddle's x-coordinate position
 * 
 * @return float The x-coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the paddle's width
 * 
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}