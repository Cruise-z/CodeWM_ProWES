#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball with default position (0, 0) and velocity (0, 0).
 */
Ball::Ball() : x_(0.0f), y_(0.0f), velocity_x_(0.0f), velocity_y_(0.0f) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Get the ball's x position
 * 
 * @return float The x coordinate of the ball's position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the ball's y position
 * 
 * @return float The y coordinate of the ball's position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Set the ball's position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the ball's x velocity
 * 
 * @return float The x component of the ball's velocity
 */
float Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Get the ball's y velocity
 * 
 * @return float The y component of the ball's velocity
 */
float Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Set the ball's velocity
 * 
 * @param vx The new x velocity
 * @param vy The new y velocity
 */
void Ball::setVelocity(float vx, float vy) {
    velocity_x_ = vx;
    velocity_y_ = vy;
}

/**
 * @brief Reverse the ball's horizontal velocity
 * 
 * This is typically called when the ball hits a vertical surface
 */
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

/**
 * @brief Reverse the ball's vertical velocity
 * 
 * This is typically called when the ball hits a horizontal surface
 */
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}