#include "Ball.h"

/**
 * @brief Construct a new Ball object with default parameters
 * 
 * Creates a ball with default position at (0, 0), 
 * zero velocity, and a radius of 5.
 */
Ball::Ball() : x_(0), y_(0), dx_(0), dy_(0), radius_(5) {}

/**
 * @brief Construct a new Ball object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param dx Initial X velocity
 * @param dy Initial Y velocity
 * @param radius Ball radius
 */
Ball::Ball(int x, int y, int dx, int dy, int radius) 
    : x_(x), y_(y), dx_(dx), dy_(dy), radius_(radius) {}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Get the current X position of the ball
 * 
 * @return int X coordinate
 */
int Ball::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return int Y coordinate
 */
int Ball::getY() const {
    return y_;
}

/**
 * @brief Set the ball's position
 * 
 * @param x New X position
 * @param y New Y position
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the ball's radius
 * 
 * @return int Radius
 */
int Ball::getRadius() const {
    return radius_;
}

/**
 * @brief Set the ball's velocity
 * 
 * @param dx New X velocity
 * @param dy New Y velocity
 */
void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}