#include "Paddle.h"

/// @brief Construct a new Paddle object
/// @param x Initial X coordinate
/// @param y Initial Y coordinate
/// @param width Width of the paddle
/// @param height Height of the paddle
Paddle::Paddle(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height) {}

/// @brief Move the paddle to the right
void Paddle::moveRight() {
    x_ += 10;
}

/// @brief Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= 10;
}

/// @brief Get the current X coordinate
/// @return X coordinate
int Paddle::getX() const {
    return x_;
}

/// @brief Get the current Y coordinate
/// @return Y coordinate
int Paddle::getY() const {
    return y_;
}

/// @brief Get the width of the paddle
/// @return Width
int Paddle::getWidth() const {
    return width_;
}

/// @brief Get the height of the paddle
/// @return Height
int Paddle::getHeight() const {
    return height_;
}