#include "Paddle.h"
#include <utility>

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position (0, 0), width (100), and height (20).
 */
Paddle::Paddle() : x_(0.0), y_(0.0), width_(100.0), height_(20.0) {}

/**
 * @brief Get the current position of the paddle
 * 
 * @return std::pair<double, double> The (x, y) position of the paddle
 */
std::pair<double, double> Paddle::getPosition() const {
    return std::make_pair(x_, y_);
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle to the right
 * 
 * Updates the paddle's x position to move it right by a fixed amount.
 */
void Paddle::moveRight() {
    x_ += 10.0; // Fixed movement amount
}

/**
 * @brief Move the paddle to the left
 * 
 * Updates the paddle's x position to move it left by a fixed amount.
 */
void Paddle::moveLeft() {
    x_ -= 10.0; // Fixed movement amount
}