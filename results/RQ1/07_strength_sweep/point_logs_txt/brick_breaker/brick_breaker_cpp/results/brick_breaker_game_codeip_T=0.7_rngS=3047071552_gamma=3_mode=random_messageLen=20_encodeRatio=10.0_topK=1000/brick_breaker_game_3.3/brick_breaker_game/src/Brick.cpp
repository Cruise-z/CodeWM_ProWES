#include "Brick.h"

/**
 * @brief Construct a new Brick object with default parameters
 */
Brick::Brick()
    : x_(0.0),
      y_(0.0),
      width_(50.0),
      height_(20.0),
      destroyed_(false) {}

/**
 * @brief Get the current X position of the brick
 * @return double X coordinate
 */
double Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * @return double Y coordinate
 */
double Brick::getY() const {
    return y_;
}

/**
 * @brief Set the position of the brick
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the width of the brick
 * @return double Width
 */
double Brick::getWidth() const {
    return width_;
}

/**
 * @brief Set the width of the brick
 * @param width New width value
 */
void Brick::setWidth(double width) {
    width_ = width;
}

/**
 * @brief Get the height of the brick
 * @return double Height
 */
double Brick::getHeight() const {
    return height_;
}

/**
 * @brief Set the height of the brick
 * @param height New height value
 */
void Brick::setHeight(double height) {
    height_ = height;
}

/**
 * @brief Destroy the brick
 * @return std::string Status message
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}

/**
 * @brief Check if the brick is destroyed
 * @return bool True if destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}