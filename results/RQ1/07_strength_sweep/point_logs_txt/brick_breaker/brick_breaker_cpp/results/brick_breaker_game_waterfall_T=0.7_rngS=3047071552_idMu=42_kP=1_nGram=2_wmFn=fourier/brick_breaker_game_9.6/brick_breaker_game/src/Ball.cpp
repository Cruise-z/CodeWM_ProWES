/*
 * Ball.cpp
 *
 * Implementation of the Ball class which represents the ball entity in the game.
 * It handles the ball's position and movement logic.
 */

#include "Ball.h"
#include <utility>

/**
 * @brief Construct a new Ball object at the origin (0, 0).
 */
Ball::Ball() : position_({0, 0}), velocity_({1, 1}) {
    // Initialize ball at origin with a default velocity
}

/**
 * @brief Move the ball one step in its current direction.
 *
 * This method updates the ball's position based on its current velocity.
 * The actual movement logic should be implemented in the source file.
 */
void Ball::move() {
    // Update position based on velocity
    position_.first += velocity_.first;
    position_.second += velocity_.second;
}

/**
 * @brief Get the current position of the ball.
 *
 * @return std::pair<int, int> The x and y coordinates of the ball's position.
 */
std::pair<int, int> Ball::getPosition() const {
    return position_;
}