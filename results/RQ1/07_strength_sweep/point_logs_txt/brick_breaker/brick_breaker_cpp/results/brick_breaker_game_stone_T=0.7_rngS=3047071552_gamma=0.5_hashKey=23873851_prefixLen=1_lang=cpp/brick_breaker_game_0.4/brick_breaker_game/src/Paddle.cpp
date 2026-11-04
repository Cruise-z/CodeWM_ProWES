#include "Paddle.h"

// Define static constants
const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;
const float Paddle::kMoveDistance = 20.0f;

// Constructor implementation
Paddle::Paddle() 
    : x_(400.0f),           // Center of screen
      y_(550.0f),           // Bottom of screen
      width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= kMoveDistance;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += kMoveDistance;
}

// Get the current X position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current Y position of the paddle
float Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the left edge of the paddle
float Paddle::getLeftEdge() const {
    return x_ - width_ / 2.0f;
}

// Get the right edge of the paddle
float Paddle::getRightEdge() const {
    return x_ + width_ / 2.0f;
}

// Get the top edge of the paddle
float Paddle::getTopEdge() const {
    return y_ - height_ / 2.0f;
}

// Get the bottom edge of the paddle
float Paddle::getBottomEdge() const {
    return y_ + height_ / 2.0f;
}