#include "Paddle.h"

/**
 * @brief Construct a new Paddle object
 * 
 * Initializes the paddle with default position (0, 0) and size (100, 20).
 */
Paddle::Paddle() : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward.
 * This method should be called each frame when the player presses the left key.
 */
void Paddle::moveLeft() {
    x_ -= 10.0f;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward.
 * This method should be called each frame when the player presses the right key.
 */
void Paddle::moveRight() {
    x_ += 10.0f;
}

/**
 * @brief Get the paddle's x position
 * 
 * @return float The x coordinate of the paddle's position
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the paddle's y position
 * 
 * @return float The y coordinate of the paddle's position
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the paddle's width
 * 
 * @return float The width of the paddle
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the paddle's height
 * 
 * @return float The height of the paddle
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Set the paddle's dimensions
 * 
 * @param width The new width of the paddle
 * @param height The new height of the paddle
 */
void Paddle::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}