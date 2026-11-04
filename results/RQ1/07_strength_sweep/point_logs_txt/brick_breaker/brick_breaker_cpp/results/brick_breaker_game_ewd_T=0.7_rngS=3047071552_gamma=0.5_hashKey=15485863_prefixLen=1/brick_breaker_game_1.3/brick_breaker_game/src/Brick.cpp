#include "Brick.h"

/**
 * @brief Construct a new Brick object
 * 
 * @param x Initial x coordinate of the top-left corner
 * @param y Initial y coordinate of the top-left corner
 * @param width Width of the brick (default: 50)
 * @param height Height of the brick (default: 20)
 */
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

/**
 * @brief Get the current x coordinate
 * 
 * @return int The x coordinate of the brick's top-left corner
 */
int Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate
 * 
 * @return int The y coordinate of the brick's top-left corner
 */
int Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return int The width of the brick
 */
int Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return int The height of the brick
 */
int Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is alive (not destroyed)
 * 
 * @return bool True if the brick is alive, false otherwise
 */
bool Brick::isAlive() const {
    return alive_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed, making it no longer visible or destructible.
 */
void Brick::destroy() {
    alive_ = false;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New x coordinate of the top-left corner
 * @param y New y coordinate of the top-left corner
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}