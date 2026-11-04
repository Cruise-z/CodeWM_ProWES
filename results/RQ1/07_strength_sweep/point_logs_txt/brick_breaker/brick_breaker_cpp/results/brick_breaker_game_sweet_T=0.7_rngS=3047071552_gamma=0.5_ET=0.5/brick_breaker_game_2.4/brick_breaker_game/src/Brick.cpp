#include "Brick.h"

/**
 * @brief Construct a new Brick object with default parameters
 * 
 * Creates a brick with default position at (0, 0), 
 * dimensions of 60x20, and sets it as alive.
 */
Brick::Brick() 
    : x_(0), y_(0), width_(60), height_(20), alive_(true) {}

/**
 * @brief Construct a new Brick object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(int x, int y, int width, int height) 
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed (not alive). This method
 * should be called when the brick is hit by the ball.
 */
void Brick::destroy() {
    alive_ = false;
}

/**
 * @brief Get the current X position of the brick
 * 
 * @return int X coordinate
 */
int Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return int Y coordinate
 */
int Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return int Width
 */
int Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return int Height
 */
int Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is currently alive
 * 
 * @return true if the brick is alive (visible)
 * @return false if the brick is destroyed (not visible)
 */
bool Brick::isAlive() const {
    return alive_;
}

/**
 * @brief Set the brick's position
 * 
 * @param x New X position
 * @param y New Y position
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}