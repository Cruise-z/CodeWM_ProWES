#include "Ball.h"

/**
 * @brief Construct a new Ball object with default properties
 * 
 * Initializes the ball at the center of the screen with zero velocity
 * and a default radius.
 */
Ball::Ball()
    : x_(400.0f),
      y_(300.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f),
      radius_(10.0f) {}

/**
 * @brief Construct a new Ball object with custom properties
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param velocity_x Initial X velocity
 * @param velocity_y Initial Y velocity
 * @param radius Ball radius
 */
Ball::Ball(float x, float y, float velocity_x, float velocity_y, float radius)
    : x_(x),
      y_(y),
      velocity_x_(velocity_x),
      velocity_y_(velocity_y),
      radius_(radius) {}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float X position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float Y position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the ball's radius
 * 
 * @return float Radius
 */
float Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the ball's X position
 * 
 * @param x New X position
 */
void Ball::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the ball's Y position
 * 
 * @param y New Y position
 */
void Ball::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the ball's position
 * 
 * @param x New X position
 * @param y New Y position
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the X velocity of the ball
 * 
 * @return float X velocity
 */
float Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Get the Y velocity of the ball
 * 
 * @return float Y velocity
 */
float Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Set the X velocity of the ball
 * 
 * @param velocity_x New X velocity
 */
void Ball::setVelocityX(float velocity_x) {
    velocity_x_ = velocity_x;
}

/**
 * @brief Set the Y velocity of the ball
 * 
 * @param velocity_y New Y velocity
 */
void Ball::setVelocityY(float velocity_y) {
    velocity_y_ = velocity_y;
}

/**
 * @brief Set the ball's velocity
 * 
 * @param velocity_x New X velocity
 * @param velocity_y New Y velocity
 */
void Ball::setVelocity(float velocity_x, float velocity_y) {
    velocity_x_ = velocity_x;
    velocity_y_ = velocity_y;
}

/**
 * @brief Reverse the X velocity (bounce off vertical surface)
 */
void Ball::reverseVelocityX() {
    velocity_x_ = -velocity_x_;
}

/**
 * @brief Reverse the Y velocity (bounce off horizontal surface)
 */
void Ball::reverseVelocityY() {
    velocity_y_ = -velocity_y_;
}