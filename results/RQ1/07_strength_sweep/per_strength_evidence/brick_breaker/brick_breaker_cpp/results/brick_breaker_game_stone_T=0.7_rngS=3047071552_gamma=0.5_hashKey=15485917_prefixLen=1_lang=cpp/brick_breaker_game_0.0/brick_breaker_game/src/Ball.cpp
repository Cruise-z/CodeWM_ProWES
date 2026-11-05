#include "Ball.h"

/**
 * @brief Construct a new Ball object with default position and velocity
 */
Ball::Ball() : x_(0.0f), y_(0.0f), dx_(0.0f), dy_(0.0f) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Move the ball according to its current velocity
 * 
 * Updates the ball's position based on its velocity vector.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Set the ball's position
 * 
 * @param x The x coordinate of the ball's position
 * @param y The y coordinate of the ball's position
 */
void Ball::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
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
 * @brief Set the ball's velocity
 * 
 * @param dx The change in x position per frame
 * @param dy The change in y position per frame
 */
void Ball::setVelocity(float dx, float dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Get the ball's velocity in x direction
 * 
 * @return float The change in x position per frame
 */
float Ball::getDx() const {
    return dx_;
}

/**
 * @brief Get the ball's velocity in y direction
 * 
 * @return float The change in y position per frame
 */
float Ball::getDy() const {
    return dy_;
}