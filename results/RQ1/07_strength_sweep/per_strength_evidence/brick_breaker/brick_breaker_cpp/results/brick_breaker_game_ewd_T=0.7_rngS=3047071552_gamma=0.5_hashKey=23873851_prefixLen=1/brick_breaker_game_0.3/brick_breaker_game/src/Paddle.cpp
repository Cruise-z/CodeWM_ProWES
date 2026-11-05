#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters
 */
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

/**
 * @brief Construct a new Paddle object with specified initial position and size
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param width Width of the paddle
 * @param height Height of the paddle
 */
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), speed_(5.0f) {}

/**
 * @brief Destroy the Paddle object
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward.
 * This method should be called when the player presses the left arrow key.
 */
void Paddle::moveLeft() {
    x_ -= speed_;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward.
 * This method should be called when the player presses the right arrow key.
 */
void Paddle::moveRight() {
    x_ += speed_;
}

/**
 * @brief Get the current x coordinate of the paddle
 * 
 * @return float The x coordinate
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the paddle
 * 
 * @return float The y coordinate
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
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}