#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball with default position at center (0, 0)
 * and default velocity (1, 1) with speed 5.0f.
 */
Ball::Ball() 
    : x_(0.0f), y_(0.0f), dx_(1.0f), dy_(1.0f), speed_(5.0f) {}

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
 */
void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

/**
 * @brief Reverse the X velocity of the ball
 * 
 * Used when the ball collides with vertical boundaries or paddles.
 */
void Ball::reverseX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the Y velocity of the ball
 * 
 * Used when the ball collides with horizontal boundaries or bricks.
 */
void Ball::reverseY() {
    dy_ = -dy_;
}