#include "Brick.h"

// Default values for brick properties
const float Brick::kDefaultWidth = 80.0f;
const float Brick::kDefaultHeight = 30.0f;

// Constructor implementation
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight),
      is_active_(true) {}

// Destructor implementation
Brick::~Brick() = default;

// Get the current X position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current Y position of the brick
float Brick::getY() const {
    return y_;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the width of the brick
float Brick::getWidth() const {
    return width_;
}

// Get the height of the brick
float Brick::getHeight() const {
    return height_;
}

// Check if the brick is currently active
bool Brick::isActive() const {
    return is_active_;
}

// Mark the brick as destroyed
void Brick::destroy() {
    is_active_ = false;
}