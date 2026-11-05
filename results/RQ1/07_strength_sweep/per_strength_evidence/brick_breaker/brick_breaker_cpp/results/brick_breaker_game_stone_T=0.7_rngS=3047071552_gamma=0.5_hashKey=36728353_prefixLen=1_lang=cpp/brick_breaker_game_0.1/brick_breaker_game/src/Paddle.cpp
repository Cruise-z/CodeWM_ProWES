#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() 
    : x_(50.0f), 
      y_(250.0f), 
      width_(10.0f), 
      height_(100.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= 10.0f;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += 10.0f;
}

// Get the paddle's x position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's y position
float Paddle::getY() const {
    return y_;
}

// Get the paddle's width
float Paddle::getWidth() const {
    return width_;
}

// Get the paddle's height
float Paddle::getHeight() const {
    return height_;
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}