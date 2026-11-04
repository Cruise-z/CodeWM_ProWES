#include "Brick.h"

// Constructor implementation
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(50.0f), 
      height_(20.0f), 
      destroyed_(false) {}

// Destructor implementation
Brick::~Brick() = default;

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

// Check if the brick is destroyed
bool Brick::isDestroyed() const {
    return destroyed_;
}

// Destroy the brick
void Brick::destroy() {
    destroyed_ = true;
}