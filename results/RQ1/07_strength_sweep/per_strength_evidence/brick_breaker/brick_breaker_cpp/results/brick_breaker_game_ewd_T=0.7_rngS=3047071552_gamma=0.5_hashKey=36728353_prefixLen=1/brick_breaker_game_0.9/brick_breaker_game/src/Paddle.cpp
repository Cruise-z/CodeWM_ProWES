#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0),
      y_(0),
      width_(100),
      height_(20),
      speed_(5) {}

// Move the paddle left or right
void Paddle::move(int direction) {
    // Move the paddle based on direction
    // Positive direction moves right, negative moves left
    x_ += direction * speed_;
}

// Set the position of the paddle
void Paddle::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

// Get the current X position of the paddle
int Paddle::getPositionX() const {
    return x_;
}

// Get the current Y position of the paddle
int Paddle::getPositionY() const {
    return y_;
}

// Get the width of the paddle
int Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
int Paddle::getHeight() const {
    return height_;
}