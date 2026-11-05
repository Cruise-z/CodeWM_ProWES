#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle at the bottom center of the screen
 */
Paddle::Paddle()
    : x_(350),      // Default center X position (assuming screen width 800, paddle width 100)
      y_(550),      // Default bottom Y position (assuming screen height 600)
      width_(100),  // Default paddle width
      height_(20) {  // Default paddle height
}

/**
 * @brief Move the paddle horizontally
 * 
 * Updates the paddle's X position by the given amount
 * 
 * @param delta_x Change in X position
 */
void Paddle::move(int delta_x) {
    x_ += delta_x;
}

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
 * @brief Get the width of the paddle
 * 
 * @return int The width
 */
int Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return int The height
 */
int Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}