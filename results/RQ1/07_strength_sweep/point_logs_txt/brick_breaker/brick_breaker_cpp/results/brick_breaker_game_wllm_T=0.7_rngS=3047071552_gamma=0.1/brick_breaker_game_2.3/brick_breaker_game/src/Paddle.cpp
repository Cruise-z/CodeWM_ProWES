#include "Paddle.h"

// Define static constants
const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;
const float Paddle::kDefaultSpeed = 8.0f;

// Constructor implementation
Paddle::Paddle() 
    : x_(400.0f), 
      y_(550.0f), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight) {
    // Initialize paddle at bottom center with default size
}

// Destructor implementation
Paddle::~Paddle() {
    // No dynamic memory allocation, so nothing to clean up
}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= kDefaultSpeed;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += kDefaultSpeed;
}

// Get the paddle's current x position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's current y position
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

// Get the paddle's left edge position
float Paddle::getLeftEdge() const {
    return x_ - width_ / 2.0f;
}

// Get the paddle's right edge position
float Paddle::getRightEdge() const {
    return x_ + width_ / 2.0f;
}

// Get the paddle's top edge position
float Paddle::getTopEdge() const {
    return y_ - height_ / 2.0f;
}

// Get the paddle's bottom edge position
float Paddle::getBottomEdge() const {
    return y_ + height_ / 2.0f;
}