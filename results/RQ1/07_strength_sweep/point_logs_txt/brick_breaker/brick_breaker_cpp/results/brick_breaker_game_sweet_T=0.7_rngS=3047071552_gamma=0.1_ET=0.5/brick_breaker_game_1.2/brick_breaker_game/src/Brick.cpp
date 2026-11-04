#include "Brick.h"

// Define static constants
const float Brick::kDefaultWidth = 75.0f;
const float Brick::kDefaultHeight = 20.0f;

// Constructor implementation
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight),
      destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

// Check if the brick is currently destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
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

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}