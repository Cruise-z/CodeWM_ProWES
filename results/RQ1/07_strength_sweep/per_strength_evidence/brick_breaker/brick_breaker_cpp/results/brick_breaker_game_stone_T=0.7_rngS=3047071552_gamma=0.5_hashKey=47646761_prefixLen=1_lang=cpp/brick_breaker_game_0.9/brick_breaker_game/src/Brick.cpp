#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

// Get the current X position
float Brick::getX() const {
    return x_;
}

// Get the current Y position
float Brick::getY() const {
    return y_;
}

// Get the brick width
float Brick::getWidth() const {
    return width_;
}

// Get the brick height
float Brick::getHeight() const {
    return height_;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}