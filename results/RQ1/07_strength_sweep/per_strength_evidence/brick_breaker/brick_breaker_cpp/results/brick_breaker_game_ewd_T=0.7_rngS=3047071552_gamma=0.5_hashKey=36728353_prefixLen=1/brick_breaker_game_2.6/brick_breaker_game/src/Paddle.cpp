#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default position and size
 * 
 * Initializes the paddle at position (0, 0) with default dimensions
 */
Paddle::Paddle()
    : x_(0), y_(0), width_(80), height_(10) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Get the current X position of the paddle
 * 
 * @return int The X coordinate
 */
int Paddle::getPositionX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return int The Y coordinate
 */
int Paddle::getPositionY() const {
    return y_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle horizontally
 * 
 * Updates the paddle's X position by the specified amount
 * 
 * @param delta_x The change in X position
 */
void Paddle::move(int delta_x) {
    x_ += delta_x;
}