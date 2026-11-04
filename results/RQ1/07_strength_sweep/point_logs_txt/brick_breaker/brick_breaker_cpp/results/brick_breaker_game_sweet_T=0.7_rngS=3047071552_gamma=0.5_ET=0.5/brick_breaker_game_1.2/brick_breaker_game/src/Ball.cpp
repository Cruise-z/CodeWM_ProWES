#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball with default position (0, 0)
 */
Ball::Ball()
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(2.0f),
      velocity_y_(2.0f) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its movement vector.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float The X coordinate of the ball's position
 */
float Ball::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float The Y coordinate of the ball's position
 */
float Ball::getPositionY() const {
    return y_;
}

/**
 * @brief Set the ball's position
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}