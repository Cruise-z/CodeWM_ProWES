/*
 * Paddle.cpp
 *
 * Implementation of the Paddle class which represents the paddle entity in the game.
 * It handles the paddle's position and movement logic.
 */

#include "Paddle.h"
#include <utility>

/**
 * @brief Construct a new Paddle object at the origin (0, 0).
 */
Paddle::Paddle() : position_({0, 0}) {
    // Initialize paddle at origin
}

/**
 * @brief Move the paddle up by one unit.
 *
 * This method updates the paddle's position by decreasing its y-coordinate.
 */
void Paddle::moveUp() {
    position_.second -= 1;
}

/**
 * @brief Move the paddle down by one unit.
 *
 * This method updates the paddle's position by increasing its y-coordinate.
 */
void Paddle::moveDown() {
    position_.second += 1;
}

/**
 * @brief Get the current position of the paddle.
 *
 * @return std::pair<int, int> The x and y coordinates of the paddle's position.
 */
std::pair<int, int> Paddle::getPosition() const {
    return position_;
}