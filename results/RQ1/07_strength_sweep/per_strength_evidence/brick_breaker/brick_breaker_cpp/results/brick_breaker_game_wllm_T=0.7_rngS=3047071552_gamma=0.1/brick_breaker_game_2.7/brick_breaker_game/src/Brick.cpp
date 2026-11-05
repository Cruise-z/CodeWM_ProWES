#include "Brick.h"

// Constructor implementation
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(50.0f), 
      height_(20.0f),
      is_active_(true) {}

// Constructor implementation with specified position
Brick::Brick(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(50.0f), 
      height_(20.0f),
      is_active_(true) {}

// Destructor implementation
Brick::~Brick() = default;

// Get the current x-coordinate of the brick
float Brick::getX() const {
    return x_;
}

// Get the current y-coordinate of the brick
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

// Check if the brick is currently active (not destroyed)
bool Brick::isActive() const {
    return is_active_;
}

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Destroy the brick
void Brick::destroy() {
    is_active_ = false;
}