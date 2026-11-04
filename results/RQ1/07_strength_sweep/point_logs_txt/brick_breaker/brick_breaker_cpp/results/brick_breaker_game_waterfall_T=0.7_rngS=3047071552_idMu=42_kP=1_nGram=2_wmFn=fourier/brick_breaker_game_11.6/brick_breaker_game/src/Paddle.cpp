/*
 * Paddle.cpp
 *
 * Implementation of the Paddle class which represents the paddle entity
 * in the Pong game. It handles the paddle's position, movement, and related properties.
 */

#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default position.
 * 
 * Initializes the paddle at the origin (0, 0).
 */
Paddle::Paddle() : position_{0.0f, 0.0f} {
    // Constructor initializes paddle at origin
}

/**
 * @brief Move the paddle upward.
 * 
 * Updates the paddle's position by moving it upwards (decreasing y-coordinate).
 */
void Paddle::moveUp() {
    position_.y -= 10.0f; // Move up by 10 units
}

/**
 * @brief Move the paddle downward.
 * 
 * Updates the paddle's position by moving it downwards (increasing y-coordinate).
 */
void Paddle::moveDown() {
    position_.y += 10.0f; // Move down by 10 units
}

/**
 * @brief Get the current position of the paddle.
 * 
 * @return Position Current position of the paddle.
 */
Position Paddle::getPosition() const {
    return position_;
}