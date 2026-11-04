#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball with default position and velocity
 */
Ball::Ball()
    : x_(400.0f),      // Default center position
      y_(300.0f),
      velocity_x_(2.0f), // Default velocity
      velocity_y_(2.0f) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball based on its current velocity
 * 
 * Updates the ball's position according to its velocity vector.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Get the current x position of the ball
 * 
 * @return float The x coordinate of the ball's position
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the ball
 * 
 * @return float The y coordinate of the ball's position
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the current x velocity of the ball
 * 
 * @return float The x component of the ball's velocity
 */
float Ball::getVelocityX() const {
    return velocity_x_;
}

/**
 * @brief Get the current y velocity of the ball
 * 
 * @return float The y component of the ball's velocity
 */
float Ball::getVelocityY() const {
    return velocity_y_;
}

/**
 * @brief Set the x position of the ball
 * 
 * @param x The new x coordinate for the ball
 */
void Ball::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the y position of the ball
 * 
 * @param y The new y coordinate for the ball
 */
void Ball::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the x velocity of the ball
 * 
 * @param vx The new x velocity for the ball
 */
void Ball::setVelocityX(float vx) {
    velocity_x_ = vx;
}

/**
 * @brief Set the y velocity of the ball
 * 
 * @param vy The new y velocity for the ball
 */
void Ball::setVelocityY(float vy) {
    velocity_y_ = vy;
}

/**
 * @brief Reverse the ball's horizontal velocity
 * 
 * This is typically used when the ball collides with a vertical surface
 */
void Ball::reverseXVelocity() {
    velocity_x_ = -velocity_x_;
}

/**
 * @brief Reverse the ball's vertical velocity
 * 
 * This is typically used when the ball collides with a horizontal surface
 */
void Ball::reverseYVelocity() {
    velocity_y_ = -velocity_y_;
}