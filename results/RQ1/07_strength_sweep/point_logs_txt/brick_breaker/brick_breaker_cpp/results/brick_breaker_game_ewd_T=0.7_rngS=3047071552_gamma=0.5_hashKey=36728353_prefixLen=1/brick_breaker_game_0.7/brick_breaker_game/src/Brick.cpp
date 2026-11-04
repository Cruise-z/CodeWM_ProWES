#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * Initializes the brick at the specified position with default size
 * and sets it as not destroyed
 * 
 * @param x X coordinate of the brick's position
 * @param y Y coordinate of the brick's position
 */
Brick::Brick(float x, float y) 
    : x_(x), y_(y), width_(80.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Get the current position of the brick
 * 
 * @return Position represented as a struct with x and y coordinates
 */
Brick::Position Brick::getPosition() const {
    return {x_, y_};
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
 * @brief Get the dimensions of the brick
 * 
 * @return Dimensions represented as a struct with width and height
 */
Brick::Dimensions Brick::getDimensions() const {
    return {width_, height_};
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed
 */
void Brick::destroy() {
    destroyed_ = true;
}