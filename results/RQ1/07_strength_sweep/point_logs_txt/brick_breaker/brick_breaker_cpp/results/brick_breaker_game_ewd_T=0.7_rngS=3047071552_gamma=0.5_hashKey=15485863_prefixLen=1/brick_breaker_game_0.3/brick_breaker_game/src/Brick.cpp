#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

// Get the current X position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current Y position of the brick
float Brick::getY() const {
    return y_;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height_;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}