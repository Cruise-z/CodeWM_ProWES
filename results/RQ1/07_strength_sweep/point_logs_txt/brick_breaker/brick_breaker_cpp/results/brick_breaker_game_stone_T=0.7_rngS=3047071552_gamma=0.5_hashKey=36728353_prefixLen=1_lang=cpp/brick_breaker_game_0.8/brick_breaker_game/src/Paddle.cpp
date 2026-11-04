#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default settings
 * 
 * Initializes the paddle at the bottom center of the screen with
 * default size and speed.
 */
Paddle::Paddle() 
    : x_(350.0f),    // Center of 800px wide screen with 100px width
      y_(550.0f),    // Near bottom of 600px high screen
      width_(100.0f),
      height_(20.0f),
      speed_(5.0f) {}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float The X coordinate
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float The Y coordinate
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float The width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float The height
 */
float Paddle::getHeight() const {
    return height_;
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
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to the left by its speed.
 */
void Paddle::moveLeft() {
    x_ -= speed_;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to the right by its speed.
 */
void Paddle::moveRight() {
    x_ += speed_;
}

/**
 * @brief Reset the paddle to its initial position
 * 
 * Sets the paddle back to the bottom center of the screen.
 */
void Paddle::reset() {
    x_ = 350.0f;  // Center of 800px wide screen with 100px width
    y_ = 550.0f;  // Near bottom of 600px high screen
}