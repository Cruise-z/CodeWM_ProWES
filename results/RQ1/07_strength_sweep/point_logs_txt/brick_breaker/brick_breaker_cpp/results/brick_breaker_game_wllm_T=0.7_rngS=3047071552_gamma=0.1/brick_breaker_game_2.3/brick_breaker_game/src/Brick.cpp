#include "Brick.h"

// Define static constants
const float Brick::kDefaultWidth = 75.0f;
const float Brick::kDefaultHeight = 20.0f;

// Constructor implementation
Brick::Brick(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight),
      destroyed_(false) {
    // Initialize brick at specified position with default size
}

// Destructor implementation
Brick::~Brick() {
    // No dynamic memory allocation, so nothing to clean up
}

// Get the brick's current x position
float Brick::getX() const {
    return x_;
}

// Get the brick's current y position
float Brick::getY() const {
    return y_;
}

// Get the brick's width
float Brick::getWidth() const {
    return width_;
}

// Get the brick's height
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

// Get the brick's left edge position
float Brick::getLeftEdge() const {
    return x_ - width_ / 2.0f;
}

// Get the brick's right edge position
float Brick::getRightEdge() const {
    return x_ + width_ / 2.0f;
}

// Get the brick's top edge position
float Brick::getTopEdge() const {
    return y_ - height_ / 2.0f;
}

// Get the brick's bottom edge position
float Brick::getBottomEdge() const {
    return y_ + height_ / 2.0f;
}