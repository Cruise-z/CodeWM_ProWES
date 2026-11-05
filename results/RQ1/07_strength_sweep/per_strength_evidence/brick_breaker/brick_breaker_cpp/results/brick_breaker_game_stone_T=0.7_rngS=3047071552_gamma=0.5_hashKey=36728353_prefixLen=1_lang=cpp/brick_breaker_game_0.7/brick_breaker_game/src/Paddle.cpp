#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters
 * 
 * Initializes the paddle with default position (0, 0), 
 * default dimensions (100.0f, 20.0f), and default speed (5.0f).
 */
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(100.0f), height_(20.0f), speed_(5.0f) {}

/**
 * @brief Construct a new Paddle object with specified parameters
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 * @param width Paddle width
 * @param height Paddle height
 * @param speed Paddle movement speed
 */
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return float X coordinate
 */
float Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return float Y coordinate
 */
float Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return float Paddle width
 */
float Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return float Paddle height
 */
float Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Get the movement speed of the paddle
 * 
 * @return float Paddle speed
 */
float Paddle::getSpeed() const {
    return speed_;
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
 * Moves the paddle horizontally to the left by its speed amount.
 * 
 * @return bool True if the paddle was moved successfully
 */
bool Paddle::moveLeft() {
    x_ -= speed_;
    return true;
}

/**
 * @brief Move the paddle right
 * 
 * Moves the paddle horizontally to the right by its speed amount.
 * 
 * @return bool True if the paddle was moved successfully
 */
bool Paddle::moveRight() {
    x_ += speed_;
    return true;
}