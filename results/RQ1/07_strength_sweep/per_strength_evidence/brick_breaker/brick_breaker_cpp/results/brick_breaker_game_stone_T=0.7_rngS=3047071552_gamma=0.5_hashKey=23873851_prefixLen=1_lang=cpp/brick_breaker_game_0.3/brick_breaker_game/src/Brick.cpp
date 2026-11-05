#include "Brick.h"

/**
 * @brief Construct a new Brick object with default parameters
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(80.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with specified initial position and size
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param width Width of the brick
 * @param height Height of the brick
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is still intact
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 */
void Brick::destroy() {
    destroyed_ = true;
}

/**
 * @brief Get the current x coordinate of the brick
 * 
 * @return float The x coordinate
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the brick
 * 
 * @return float The y coordinate
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}