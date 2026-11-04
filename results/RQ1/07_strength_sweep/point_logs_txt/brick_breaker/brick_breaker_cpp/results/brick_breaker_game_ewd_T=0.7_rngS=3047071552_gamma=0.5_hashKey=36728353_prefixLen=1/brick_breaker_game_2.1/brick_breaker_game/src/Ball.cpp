#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Initial velocity in x direction
 * @param dy Initial velocity in y direction
 * @param radius Ball radius (default: 10.0f)
 */
Ball::Ball(float x, float y, float dx, float dy, float radius)
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

/**
 * @brief Move the ball based on its current velocity
 * 
 * Updates the ball's position according to its velocity components.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current x coordinate
 * 
 * @return float X coordinate of the ball's center
 */
float Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return float Y coordinate of the ball's center
 */
float Ball::getY() const {
    return y_;
}

/**
 * @brief Get the x velocity
 * 
 * @return float Velocity in x direction
 */
float Ball::getDX() const {
    return dx_;
}

/**
 * @brief Get the y velocity
 * 
 * @return float Velocity in y direction
 */
float Ball::getDY() const {
    return dy_;
}

/**
 * @brief Get the ball radius
 * 
 * @return float Ball radius
 */
float Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the x velocity
 * 
 * @param dx New velocity in x direction
 */
void Ball::setDX(float dx) {
    dx_ = dx;
}

/**
 * @brief Set the y velocity
 * 
 * @param dy New velocity in y direction
 */
void Ball::setDY(float dy) {
    dy_ = dy;
}