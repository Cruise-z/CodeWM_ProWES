#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle at the bottom center of the screen
 */
Paddle::Paddle() 
    : x_(350.0f), y_(550.0f), width_(100.0f), height_(20.0f) {}

/**
 * @brief Get the current position of the paddle
 * 
 * @return Position represented as a struct with x and y coordinates
 */
Paddle::Position Paddle::getPosition() const {
    return {x_, y_};
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle to the right
 * 
 * Updates the paddle's x position to move it right
 */
void Paddle::moveRight() {
    x_ += 20.0f;
}

/**
 * @brief Move the paddle to the left
 * 
 * Updates the paddle's x position to move it left
 */
void Paddle::moveLeft() {
    x_ -= 20.0f;
}