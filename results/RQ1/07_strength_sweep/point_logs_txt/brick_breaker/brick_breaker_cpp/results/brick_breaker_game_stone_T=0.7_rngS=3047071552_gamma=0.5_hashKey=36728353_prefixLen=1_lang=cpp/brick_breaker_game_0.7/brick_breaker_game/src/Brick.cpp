#include "Brick.h"

/**
 * @brief Construct a new Brick object with default parameters
 * 
 * Initializes the brick with default position (0, 0), 
 * default dimensions (50.0f, 20.0f), and undestroyed state.
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with specified parameters
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float X coordinate
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float Y coordinate
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float Brick width
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float Brick height
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 * 
 * @return bool True if the brick was successfully destroyed, false if already destroyed
 */
bool Brick::destroy() {
    if (!destroyed_) {
        destroyed_ = true;
        return true;
    }
    return false;
}