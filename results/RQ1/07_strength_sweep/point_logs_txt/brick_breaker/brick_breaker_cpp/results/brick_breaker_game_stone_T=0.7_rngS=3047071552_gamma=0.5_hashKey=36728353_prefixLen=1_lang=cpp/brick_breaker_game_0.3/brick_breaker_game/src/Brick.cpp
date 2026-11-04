#include "Brick.h"

// Constructor implementation
Brick::Brick(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(80.0f), 
      height_(30.0f),
      is_alive_(true) {}

// Destructor implementation
Brick::~Brick() = default;

// Get the current x position of the brick
float Brick::getX() const {
    return x_;
}

// Get the current y position of the brick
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

// Check if the brick is currently alive
bool Brick::isAlive() const {
    return is_alive_;
}

// Mark the brick as destroyed
void Brick::destroy() {
    is_alive_ = false;
}

// Set the position of the brick
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}