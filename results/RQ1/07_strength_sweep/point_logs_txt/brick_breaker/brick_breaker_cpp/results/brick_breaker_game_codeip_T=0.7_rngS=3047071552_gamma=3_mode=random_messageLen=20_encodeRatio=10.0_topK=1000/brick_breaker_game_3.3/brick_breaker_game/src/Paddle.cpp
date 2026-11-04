#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default parameters
 */
Paddle::Paddle()
    : x_(0.0),
      y_(0.0),
      width_(100.0),
      height_(20.0) {}

/**
 * @brief Get the current X position of the paddle
 * @return double X coordinate
 */
double Paddle::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the paddle
 * @return double Y coordinate
 */
double Paddle::getY() const {
    return y_;
}

/**
 * @brief Set the position of the paddle
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Paddle::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the paddle horizontally
 * @param deltaX Change in X position
 * @return std::string Status message
 */
std::string Paddle::move(double deltaX) {
    x_ += deltaX;
    return "Paddle moved successfully";
}

/**
 * @brief Get the width of the paddle
 * @return double Width
 */
double Paddle::getWidth() const {
    return width_;
}

/**
 * @brief Set the width of the paddle
 * @param width New width value
 */
void Paddle::setWidth(double width) {
    width_ = width;
}

/**
 * @brief Get the height of the paddle
 * @return double Height
 */
double Paddle::getHeight() const {
    return height_;
}

/**
 * @brief Set the height of the paddle
 * @param height New height value
 */
void Paddle::setHeight(double height) {
    height_ = height;
}