#include "Brick.h"

// Define static constants
const float Brick::kDefaultWidth = 50.0f;
const float Brick::kDefaultHeight = 20.0f;

// Constructor implementation
Brick::Brick(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight),
      destroyed_(false) {
}

// Destructor implementation
Brick::~Brick() = default;

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}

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

// Get the left edge of the brick
float Brick::getLeftEdge() const {
    return x_ - width_ / 2.0f;
}

// Get the right edge of the brick
float Brick::getRightEdge() const {
    return x_ + width_ / 2.0f;
}

// Get the top edge of the brick
float Brick::getTopEdge() const {
    return y_ - height_ / 2.0f;
}

// Get the bottom edge of the brick
float Brick::getBottomEdge() const {
    return y_ + height_ / 2.0f;
}