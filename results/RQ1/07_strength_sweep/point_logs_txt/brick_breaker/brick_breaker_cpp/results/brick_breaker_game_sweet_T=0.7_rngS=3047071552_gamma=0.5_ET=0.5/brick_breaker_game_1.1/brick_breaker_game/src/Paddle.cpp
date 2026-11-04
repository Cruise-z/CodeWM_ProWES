#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position (0, 0)
 */
Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      direction_(0),
      speed_(3.0f) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle according to its current direction
 * 
 * Updates the paddle's position based on its movement direction.
 * This method should be called each frame to animate the paddle.
 */
void Paddle::move() {
    x_ += direction_ * speed_;
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float The X coordinate of the paddle's position
 */
float Paddle::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float The Y coordinate of the paddle's position
 */
float Paddle::getPositionY() const {
    return y_;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}