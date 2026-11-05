/*
 * Ball.cpp
 *
 * Implementation of the Ball class which represents the ball entity
 * in the Pong game. It handles the ball's position, movement, and related properties.
 */

#include "Ball.h"

/**
 * @brief Construct a new Ball object with default position.
 * 
 * Initializes the ball at the origin (0, 0) with zero velocity.
 */
Ball::Ball() : position_{0.0f, 0.0f}, velocity_{2.0f, 2.0f} {
    // Constructor initializes ball at origin with default velocity
}

/**
 * @brief Move the ball according to its current velocity.
 * 
 * Updates the ball's position based on its velocity. This method should be called
 * each frame to animate the ball's movement.
 */
void Ball::move() {
    position_.x += velocity_.x;
    position_.y += velocity_.y;
}

/**
 * @brief Get the current position of the ball.
 * 
 * @return Position Current position of the ball.
 */
Position Ball::getPosition() const {
    return position_;
}