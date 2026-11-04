#include "Ball.h"

/**
 * @brief Construct a new Ball object with default position and velocity
 * 
 * Initializes the ball at position (0, 0) with no velocity
 */
Ball::Ball()
    : x_(0), y_(0), dx_(0), dy_(0) {}

/**
 * @brief Destroy the Ball object
 */
Ball::~Ball() = default;

/**
 * @brief Get the current X position of the ball
 * 
 * @return int The X coordinate
 */
int Ball::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the ball
 * 
 * @return int The Y coordinate
 */
int Ball::getPositionY() const {
    return y_;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity (dx, dy)
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}