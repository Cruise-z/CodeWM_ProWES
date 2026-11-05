#include "Paddle.h"

// Default values for paddle properties
const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;
const float Paddle::kSpeed = 8.0f;

// Constructor implementation
Paddle::Paddle() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= kSpeed;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += kSpeed;
}

// Get the current X position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current Y position of the paddle
float Paddle::getY() const {
    return y_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}