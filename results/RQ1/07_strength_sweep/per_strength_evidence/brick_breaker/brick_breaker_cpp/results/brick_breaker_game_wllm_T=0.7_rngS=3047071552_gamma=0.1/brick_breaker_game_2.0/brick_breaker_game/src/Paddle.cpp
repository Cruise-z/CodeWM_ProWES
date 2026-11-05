#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(100.0f), 
      height_(10.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle vertically
void Paddle::move(float dy) {
    y_ += dy;
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the paddle's current x-position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's current y-position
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

// Set the paddle's width
void Paddle::setWidth(float width) {
    width_ = width;
}

// Set the paddle's height
void Paddle::setHeight(float height) {
    height_ = height;
}