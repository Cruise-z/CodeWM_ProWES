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
      is_active_(true) {}

// Destructor implementation
Brick::~Brick() = default;

// Check if the brick is currently active (not destroyed)
bool Brick::isActive() const {
    return is_active_;
}

// Destroy the brick
void Brick::destroy() {
    is_active_ = false;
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