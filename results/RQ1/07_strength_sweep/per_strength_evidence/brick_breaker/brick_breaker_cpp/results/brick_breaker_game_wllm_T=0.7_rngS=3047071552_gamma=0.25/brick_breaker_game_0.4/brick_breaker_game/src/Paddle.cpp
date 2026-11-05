#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(100.0f),
      height_(20.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= 10.0f;  // Move left by 10 units
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += 10.0f;  // Move right by 10 units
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

// Set the paddle's dimensions
void Paddle::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}