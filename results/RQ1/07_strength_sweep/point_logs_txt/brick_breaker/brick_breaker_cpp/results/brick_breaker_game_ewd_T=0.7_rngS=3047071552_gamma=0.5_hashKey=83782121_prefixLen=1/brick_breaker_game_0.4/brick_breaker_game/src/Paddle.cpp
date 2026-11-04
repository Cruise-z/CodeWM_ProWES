#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default properties
 * 
 * Initializes the paddle at the bottom center of the screen with 
 * default dimensions and speed.
 */
Paddle::Paddle()
    : x_(350.0f),
      y_(550.0f),
      width_(100.0f),
      height_(20.0f),
      speed_(5.0f) {}

/**
 * @brief Construct a new Paddle object with custom properties
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Paddle width
 * @param height Paddle height
 * @param speed Movement speed
 */
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      speed_(speed) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it left by its speed.
 */
void Paddle::moveLeft() {
    x_ -= speed_;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it right by its speed.
 */
void Paddle::moveRight() {
    x_ += speed_;
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float X position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float Y position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the paddle's width
 * 
 * @return float Width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the paddle's height
 * 
 * @return float Height
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the paddle's speed
 * 
 * @return float Speed
 */
float Paddle::getSpeed() const {
    return speed_;
}

/**
 * @brief Set the paddle's X position
 * 
 * @param x New X position
 */
void Paddle::setX(float x) {
    x_ = x;
}

/**
 * @brief Set the paddle's Y position
 * 
 * @param y New Y position
 */
void Paddle::setY(float y) {
    y_ = y;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x New X position
 * @param y New Y position
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}