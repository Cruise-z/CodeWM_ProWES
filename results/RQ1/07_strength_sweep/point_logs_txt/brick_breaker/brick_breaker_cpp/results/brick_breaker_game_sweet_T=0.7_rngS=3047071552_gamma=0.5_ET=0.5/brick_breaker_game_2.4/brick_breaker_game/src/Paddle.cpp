#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters
 * 
 * Creates a paddle with default position at (0, 0), 
 * dimensions of 80x10, and a speed of 5.
 */
Paddle::Paddle() 
    : x_(0), y_(0), width_(80), height_(10), speed_(5) {}

/**
 * @brief Construct a new Paddle object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Paddle width
 * @param height Paddle height
 * @param speed Movement speed
 */
Paddle::Paddle(int x, int y, int width, int height, int speed) 
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

/**
 * @brief Move the paddle left
 * 
 * Updates the paddle's position to move it leftward
 * based on its speed.
 */
void Paddle::moveLeft() {
    x_ -= speed_;
}

/**
 * @brief Move the paddle right
 * 
 * Updates the paddle's position to move it rightward
 * based on its speed.
 */
void Paddle::moveRight() {
    x_ += speed_;
}

/**
 * @brief Get the current X position of the paddle
 * 
 * @return int X coordinate
 */
int Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * 
 * @return int Y coordinate
 */
int Paddle::getY() const {
    return y_;
}

/**
 * @brief Get the width of the paddle
 * 
 * @return int Width
 */
int Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the paddle
 * 
 * @return int Height
 */
int Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the paddle's position
 * 
 * @param x New X position
 * @param y New Y position
 */
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the paddle's speed
 * 
 * @return int Speed
 */
int Paddle::getSpeed() const {
    return speed_;
}