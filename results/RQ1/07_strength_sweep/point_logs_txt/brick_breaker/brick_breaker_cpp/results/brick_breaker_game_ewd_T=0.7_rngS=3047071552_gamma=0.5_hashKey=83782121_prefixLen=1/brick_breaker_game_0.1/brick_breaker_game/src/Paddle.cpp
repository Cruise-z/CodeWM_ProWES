#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(20.0f),
      height_(100.0f),
      speed_(5.0f) {
}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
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