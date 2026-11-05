#include "Ball.h"

/**
 * @brief Construct a new Ball object with default parameters
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(1.0f), dy_(1.0f), speed_(1.0f) {}

/**
 * @brief Construct a new Ball object with specified initial position
 * 
 * @param x Initial X position
 * @param y Initial Y position
 */
Ball::Ball(float x, float y) : x_(x), y_(y), dx_(1.0f), dy_(1.0f), speed_(1.0f) {}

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
 * @brief Set the position of the ball
 * 
 * @param x New X position
 * @param y New Y position
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity
 */
void Ball::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

/**
 * @brief Reverse the ball's horizontal direction
 * 
 * Changes the sign of the X velocity
 */
void Ball::reverseX() {
    dx_ = -dx_;
}

/**
 * @brief Reverse the ball's vertical direction
 * 
 * Changes the sign of the Y velocity
 */
void Ball::reverseY() {
    dy_ = -dy_;
}

/**
 * @brief Set the ball's speed
 * 
 * @param speed New speed value
 */
void Ball::setSpeed(float speed) {
    speed_ = speed;
}

/**
 * @brief Get the current speed of the ball
 * 
 * @return float Current speed
 */
float Ball::getSpeed() const {
    return speed_;
}