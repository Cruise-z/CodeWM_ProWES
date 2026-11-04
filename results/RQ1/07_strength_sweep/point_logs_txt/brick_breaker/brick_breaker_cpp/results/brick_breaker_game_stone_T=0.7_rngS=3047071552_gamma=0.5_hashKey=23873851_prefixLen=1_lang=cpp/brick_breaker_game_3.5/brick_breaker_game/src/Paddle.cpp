#include "Paddle.h"

// Constructor implementation
Paddle::Paddle()
    : x_(0),
      y_(0),
      width_(100),
      height_(10) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= 10;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += 10;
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