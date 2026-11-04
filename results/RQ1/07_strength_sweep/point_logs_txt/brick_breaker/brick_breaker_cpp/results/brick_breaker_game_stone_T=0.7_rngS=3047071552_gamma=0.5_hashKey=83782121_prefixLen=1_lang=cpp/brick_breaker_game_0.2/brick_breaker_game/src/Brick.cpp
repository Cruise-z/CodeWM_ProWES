#include "Brick.h"

// Default constructor
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(50.0f), 
      height_(20.0f), 
      destroyed_(false) {}

// Constructor with custom properties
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

// Set the brick's position
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the brick's width
void Brick::setWidth(float width) {
    width_ = width;
}

// Set the brick's height
void Brick::setHeight(float height) {
    height_ = height;
}