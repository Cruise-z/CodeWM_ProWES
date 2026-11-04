#include "Ball.h"

/**
 * @brief Construct a new Ball object with default parameters
 * 
 * Initializes the ball with default position (0, 0), zero velocity,
 * and a default radius of 10.0f.
 */
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f), radius_(10.0f) {}

/**
 * @brief Construct a new Ball object with specified parameters
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 * @param dx Initial X velocity
 * @param dy Initial Y velocity
 * @param radius Ball radius
 */
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

/**
 * @brief Get the current X position of the ball
 * 
 * @return float X coordinate
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return float Y coordinate
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the X velocity of the ball
 * 
 * @return float X velocity
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the Y velocity of the ball
 * 
 * @return float Y velocity
 */
float Ball::getDy() const {
    return dy_;
}

/**
 * @brief Get the radius of the ball
 * 
 * @return float Ball radius
 */
float Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the velocity of the ball
 * 
 * @param dx New X velocity
 * @param dy New Y velocity
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball.
 * 
 * @return bool True if the ball was moved successfully
 */
bool Ball::move() {
    x_ += dx_;
    y_ += dy_;
    return true;
}