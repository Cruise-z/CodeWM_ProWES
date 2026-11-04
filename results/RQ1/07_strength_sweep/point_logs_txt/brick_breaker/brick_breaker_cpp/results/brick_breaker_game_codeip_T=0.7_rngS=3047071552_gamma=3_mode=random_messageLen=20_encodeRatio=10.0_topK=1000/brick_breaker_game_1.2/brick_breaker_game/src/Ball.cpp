#include "Ball.h"
#include <utility>

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball with default position (0, 0) and default velocity (1, 1).
 */
Ball::Ball() : x_(0.0), y_(0.0), dx_(1.0), dy_(1.0) {}

/**
 * @brief Get the current position of the ball
 * 
 * @return std::pair<double, double> The (x, y) position of the ball
 */
std::pair<double, double> Ball::getPosition() const {
    return std::make_pair(x_, y_);
}

/**
 * @brief Set the position of the ball
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Ball::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}