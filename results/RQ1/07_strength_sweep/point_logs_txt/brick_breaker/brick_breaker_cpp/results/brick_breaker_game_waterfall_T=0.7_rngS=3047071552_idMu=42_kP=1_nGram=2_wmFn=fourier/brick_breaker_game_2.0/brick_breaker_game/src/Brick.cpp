#include "Brick.h"

/// @brief Construct a new Brick object
/// @param x Initial X coordinate
/// @param y Initial Y coordinate
/// @param width Width of the brick
/// @param height Height of the brick
Brick::Brick(int x, int y, int width, int height)
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

/// @brief Destroy the brick
void Brick::destroy() {
    alive_ = false;
}

/// @brief Check if the brick is still alive
/// @return True if the brick is alive, false otherwise
bool Brick::isAlive() const {
    return alive_;
}

/// @brief Get the current X coordinate
/// @return X coordinate
int Brick::getX() const {
    return x_;
}

/// @brief Get the current Y coordinate
/// @return Y coordinate
int Brick::getY() const {
    return y_;
}

/// @brief Get the width of the brick
/// @return Width
int Brick::getWidth() const {
    return width_;
}

/// @brief Get the height of the brick
/// @return Height
int Brick::getHeight() const {
    return height_;
}