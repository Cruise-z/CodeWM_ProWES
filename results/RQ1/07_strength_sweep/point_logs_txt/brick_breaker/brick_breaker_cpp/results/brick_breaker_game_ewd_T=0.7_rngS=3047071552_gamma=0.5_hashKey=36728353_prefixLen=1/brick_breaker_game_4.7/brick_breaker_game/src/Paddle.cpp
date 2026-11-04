#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position and dimensions
 */
Paddle::Paddle()
    : x_(50.0f),      // Default left position
      y_(250.0f),     // Default center position vertically
      width_(10.0f),  // Default width
      height_(100.0f) { // Default height
}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle up
 * 
 * Updates the paddle's position to move it upwards
 */
void Paddle::moveUp() {
    y_ -= 10.0f; // Move up by 10 units
}

/**
 * @brief Move the paddle down
 * 
 * Updates the paddle's position to move it downwards
 */
void Paddle::moveDown() {
    y_ += 10.0f; // Move down by 10 units
}

/**
 * @brief Get the current x position of the paddle
 * 
 * @return float The x coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the paddle
 * 
 * @return float The y coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the x position of the paddle
 * 
 * @param x The new x coordinate for the paddle
 */
void Paddle::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the y position of the paddle
 * 
 * @param y The new y coordinate for the paddle
 */
void Paddle::setY(float y) {
    y_ = y;
}