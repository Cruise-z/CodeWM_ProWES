#include "Brick.h"

// Constructor implementation
Brick::Brick()
    : x_(0),
      y_(0),
      width_(50),
      height_(20),
      destroyed_(false) {}

// Set the position of the brick
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Set the dimensions of the brick
void Brick::setDimensions(int width, int height) {
    width_ = width;
    height_ = height;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

// Get the current X position of the brick
int Brick::getPositionX() const {
    return x_;
}

// Get the current Y position of the brick
int Brick::getPositionY() const {
    return y_;
}

// Get the width of the brick
int Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
int Brick::getHeight() const {
    return height_;
}

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}