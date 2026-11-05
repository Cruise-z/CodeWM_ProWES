#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball at the center of the screen with zero velocity
 */
Ball::Ball() : x_(400.0f), y_(300.0f), dx_(0.0f), dy_(0.0f) {}

/**
 * @brief Get the current position of the ball
 * 
 * @return Position represented as a struct with x and y coordinates
 */
Ball::Position Ball::getPosition() const {
    return {x_, y_};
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
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity
 */
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}