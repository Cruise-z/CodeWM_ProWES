#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle at the center of the screen
 */
Paddle::Paddle()
    : x_(350.0f),      // Center of screen (assuming 800x600, paddle width 100)
      y_(550.0f),      // Near bottom of screen (assuming 800x600)
      width_(100.0f),  // Standard paddle width
      height_(20.0f),  // Standard paddle height
      speed_(5.0f) {}  // Standard movement speed

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle up
 * 
 * Updates the paddle's position to move it upwards
 * 
 * @return bool True if movement was successful, false otherwise
 */
bool Paddle::moveUp() {
    y_ -= speed_;
    return true;
}

/**
 * @brief Move the paddle down
 * 
 * Updates the paddle's position to move it downwards
 * 
 * @return bool True if movement was successful, false otherwise
 */
bool Paddle::moveDown() {
    y_ += speed_;
    return true;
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
 * @brief Set the position of the paddle
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the speed of the paddle
 * 
 * @param speed The new speed value
 */
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}