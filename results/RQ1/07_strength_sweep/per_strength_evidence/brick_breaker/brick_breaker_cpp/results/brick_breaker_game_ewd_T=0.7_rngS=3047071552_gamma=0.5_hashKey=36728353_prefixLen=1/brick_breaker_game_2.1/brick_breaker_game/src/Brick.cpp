#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * @param x Initial x coordinate of the brick's left edge
 * @param y Initial y coordinate of the brick's top edge
 * @param width Width of the brick (default: 50.0f)
 * @param height Height of the brick (default: 20.0f)
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed, making it invisible and inactive.
 */
void Brick::destroy() {
    alive_ = false;
}

/**
 * @brief Check if the brick is alive
 * 
 * @return true if the brick is visible and active
 * @return false if the brick has been destroyed
 */
bool Brick::isAlive() const {
    return alive_;
}

/**
 * @brief Get the current x coordinate
 * 
 * @return float X coordinate of the brick's left edge
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return float Y coordinate of the brick's top edge
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the brick width
 * 
 * @return float Width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the brick height
 * 
 * @return float Height of the brick
 */
float Brick::getHeight() const {
    return height_;
}