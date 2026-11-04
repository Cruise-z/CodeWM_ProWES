#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball with default position (0, 0) and zero velocity.
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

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
 * @brief Move the ball based on its velocity
 * 
 * Updates the ball's position according to its current velocity.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Reverse the horizontal direction of the ball
 * 
 * Changes the sign of the horizontal velocity.
 */
void Ball::reverseDX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the vertical direction of the ball
 * 
 * Changes the sign of the vertical velocity.
 */
void Ball::reverseDY() {
    dy_ = -dy_;
}