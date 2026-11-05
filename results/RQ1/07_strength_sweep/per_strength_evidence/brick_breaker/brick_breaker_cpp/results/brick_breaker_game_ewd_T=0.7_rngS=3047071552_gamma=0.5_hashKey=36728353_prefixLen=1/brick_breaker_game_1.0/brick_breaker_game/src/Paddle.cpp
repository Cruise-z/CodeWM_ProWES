#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default values
 */
Paddle::Paddle()
    : x_position(0),
      y_position(0),
      width(80),
      height(10) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle to the left
 * 
 * Updates the paddle's X position to move it leftward
 */
void Paddle::moveLeft() {
    x_position -= 10;
}

/**
 * @brief Move the paddle to the right
 * 
 * Updates the paddle's X position to move it rightward
 */
void Paddle::moveRight() {
    x_position += 10;
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return int The X coordinate
 */
int Paddle::getPositionX() const {
    return x_position;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return int The Y coordinate
 */
int Paddle::getPositionY() const {
    return y_position;
}

/**
 * @brief Set the position of the paddle
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(int x, int y) {
    x_position = x;
    y_position = y;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return int The width
 */
int Paddle::getWidth() const {
    return width;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return int The height
 */
int Paddle::getHeight() const {
    return height;
}