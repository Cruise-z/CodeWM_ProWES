#include "Ball.h"

/**
 * @brief Construct a new Ball object
 * 
 * Initializes the ball at the center of the screen with zero velocity.
 */
Ball::Ball() : position(400, 300), velocity(0, 0) {}

/**
 * @brief Get the current position of the ball
 * 
 * @return std::pair<int, int> The (x, y) position of the ball
 */
std::pair<int, int> Ball::getPosition() const {
    return position;
}

/**
 * @brief Set the position of the ball
 * 
 * @param x The x coordinate
 * @param y The y coordinate
 */
void Ball::setPosition(int x, int y) {
    position.first = x;
    position.second = y;
}

/**
 * @brief Move the ball according to its velocity
 * 
 * Updates the ball's position based on its current velocity.
 */
void Ball::move() {
    position.first += velocity.first;
    position.second += velocity.second;
}

/**
 * @brief Reverse the ball's horizontal velocity
 * 
 * Changes the direction of the ball horizontally.
 */
void Ball::reverseHorizontalVelocity() {
    velocity.first = -velocity.first;
}

/**
 * @brief Reverse the ball's vertical velocity
 * 
 * Changes the direction of the ball vertically.
 */
void Ball::reverseVerticalVelocity() {
    velocity.second = -velocity.second;
}

/**
 * @brief Set the ball's velocity
 * 
 * @param dx The horizontal velocity
 * @param dy The vertical velocity
 */
void Ball::setVelocity(int dx, int dy) {
    velocity.first = dx;
    velocity.second = dy;
}